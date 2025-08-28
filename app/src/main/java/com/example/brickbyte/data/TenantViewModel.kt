package com.example.bruh.data

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.brickbyte.models.Tenant
import com.example.brickbyte.navigation.ROUTE_TENANT_DASHBOARD
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

class TenantViewModel:ViewModel() {
    val cloudinaryUrl="https://api.cloudinary.com/v1_1/dwxnoqvli/image/upload"
    val uploadPreset = "app_images"
    fun uploadTenant(imageUri: Uri?,fullname:String,apartmentname:String,phone_number:String,email:String ,context: Context,navController:NavController){
        viewModelScope.launch ( Dispatchers.IO ){
            try {
                val imageUrl= imageUri?.let { uploadToCloudinary(context,it) }
                val ref=FirebaseDatabase.getInstance().getReference("Tenants").push()
                val tenantData = mapOf(
                    "id" to ref.key,
                    "fullname" to fullname,
                    "apartmentname" to apartmentname,
                    "phone_number" to phone_number,
                    "email" to email,
                    "imageUrl" to imageUrl,
                )
                ref.setValue(tenantData).await()
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"Tenant Saved Successfully",Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_TENANT_DASHBOARD)
                }
            }catch (e:Exception){
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"Tenant not saved",Toast.LENGTH_LONG).show()
                }
            }
        }
    }
    private fun uploadToCloudinary(context: Context,uri: Uri):String{
        val contentResolver=context.contentResolver
        val inputStream:InputStream? =contentResolver.openInputStream(uri)
        val fileBytes=inputStream?.readBytes() ?:throw Exception("Image read failed")
        val requestBody = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart("file","image.jpg",
                RequestBody.create("image/*".toMediaTypeOrNull(),fileBytes))
            .addFormDataPart("upload_preset",uploadPreset).build()
        val request= Request.Builder().url(cloudinaryUrl).post(requestBody).build()
        val response=OkHttpClient().newCall(request).execute()
        if (!response.isSuccessful)throw Exception("Upload Failed")
        val responseBody=response.body?.string()
        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody?: "")?.groupValues?.get(1)
        return secureUrl ?: throw Exception("Failed to get image URL")
    }
    private val _tenants = mutableStateListOf<Tenant>()
    val tenants:List<Tenant> = _tenants

    fun fetchTenants(context: Context){
        val ref= FirebaseDatabase.getInstance().getReference("Tenants")
        ref.get().addOnSuccessListener{ snapshot ->
            _tenants.clear()
            for(child in snapshot.children){
                val tenant = child.getValue(Tenant::class.java)
                tenant?.let{
                    it.id = child.key.toString()
                    _tenants.add(it) }
            }

        }.addOnFailureListener{
            Toast.makeText(context,"Failed to load tenants", Toast.LENGTH_LONG).show()
        }
    }
    fun deleteTenant(tenantId: String,context: Context){
        val ref= FirebaseDatabase.getInstance().getReference("Tenants").child(tenantId)
        ref.removeValue().addOnSuccessListener {
            _tenants.removeAll{it.id==tenantId}
        }.addOnFailureListener{
            Toast.makeText(context,"Tenant not deleted",Toast.LENGTH_LONG).show()
        }
    }
    fun updateTenant(
        tenantId: String,
        imageUri: Uri?,
        fullname: String,
        apartmentname: String,
        phonenumber: String,
        email: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                // Upload image only if provided
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) }

                // Only add imageUrl if not null
                val updateTenant = mutableMapOf<String, Any>(
                    "id" to tenantId,
                    "fullname" to fullname,
                    "apartmentname" to apartmentname,
                    "phonenumber" to phonenumber,
                    "email" to email
                )
                if (imageUrl != null) {
                    updateTenant["imageUrl"] = imageUrl
                }

                val ref = FirebaseDatabase.getInstance()
                    .getReference("Tenants")
                    .child(tenantId)

                // ✅ use updateChildren so we don’t overwrite other fields
                ref.updateChildren(updateTenant).await()

                fetchTenants(context)

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Tenant updated successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_TENANT_DASHBOARD)
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Update failed: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

}

