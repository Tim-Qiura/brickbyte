package com.example.brickbyte.viewmodel

import android.content.Context
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.brickbyte.navigation.ROUTE_LANDLORD_DASHBOARD
import com.example.brickbyte.navigation.ROUTE_LANDLORD_LOGIN

import com.example.brickbyte.navigation.ROUTE_TENANT_DASHBOARD
import com.example.brickbyte.navigation.ROUTE_TENANT_LOGIN_SCREEN
import com.example.bruh.models.UserModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AuthViewModel:ViewModel(){
    private val auth: FirebaseAuth=FirebaseAuth.getInstance()
    fun signup(fullname:String, email:String,password:String,confirm_password:String,phonenumber:String,apartmentname:String,imageUri: Uri?,navController: NavController,context: Context) {
        if (fullname.isBlank() || email.isBlank() || password.isBlank() || confirm_password.isBlank()) {
            Toast.makeText(context, "Please fill in all the fields", Toast.LENGTH_LONG).show()
            return
        }
        if (password != confirm_password){
            Toast.makeText(context,"Password does not match",Toast.LENGTH_LONG).show()
            return
        }
        auth.createUserWithEmailAndPassword(email,password).addOnCompleteListener{
                task ->
            if (task.isSuccessful){
                val userId = auth.currentUser?.uid ?: ""
                val user = UserModel(fullname = fullname,email=email,userId=userId, phoneNumber = phonenumber, apartmentName = apartmentname,)

                saveUserToDatabase(user,navController,context)
            } else{
                Toast.makeText(context,task.exception?.message?:"Registration Failed.", Toast.LENGTH_LONG).show()
            }
        }
    }
    private fun saveUserToDatabase(user:UserModel,navController: NavController,context: Context){
        val dbRef = FirebaseDatabase.getInstance().getReference("User/${user.userId}")
        dbRef.setValue(user).addOnCompleteListener{
                task->
            if (task.isSuccessful){
                Toast.makeText(context,"User Registered Successfully",
                    Toast.LENGTH_LONG).show()
                navController.navigate(ROUTE_LANDLORD_LOGIN){
                    popUpTo(0)
                }
            }else{
                Toast.makeText(context,task.exception?.message?:"Failed to save user",
                    Toast.LENGTH_LONG).show()
            }
        }
    }
    fun login(email: String,password: String,navController: NavController,context: Context){
        if (email.isBlank() || password.isBlank()){
            Toast.makeText(context,"Email and Password required",Toast.LENGTH_LONG).show()
            return
        }
        auth.signInWithEmailAndPassword(email,password).addOnCompleteListener{
                task ->
            if (task.isSuccessful){
                Toast.makeText(context,"Login Successful",Toast.LENGTH_LONG).show()
                navController.navigate(ROUTE_LANDLORD_DASHBOARD){
                    popUpTo(0)
                }
            }else{
                Toast.makeText(context,task.exception?.message?:"Login Failed",Toast.LENGTH_LONG).show()
            }
        }

    }
    fun logout(navController: NavController,context: Context){
        FirebaseAuth.getInstance().signOut()
        navController.navigate(ROUTE_TENANT_LOGIN_SCREEN){
            popUpTo(ROUTE_LANDLORD_DASHBOARD){inclusive=true}
        }
    }
}