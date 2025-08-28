// File: models/CloudinaryHelper.kt
package com.example.brickbyte.models

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import java.util.concurrent.TimeUnit

// Use 'object' to create a singleton. This is the main fix.
object CloudinaryHelper {

    // Best Practice: Create one OkHttpClient and reuse it.
    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(60, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .writeTimeout(60, TimeUnit.SECONDS)
        .build()

    private const val cloudinaryUrl = "https://api.cloudinary.com/v1_1/YOUR_CLOUD_NAME/image/upload"
    private const val uploadPreset = "YOUR_UPLOAD_PRESET"

    suspend fun uploadToCloudinary(context: Context, uri: Uri): String {
        // Ensure this runs on a background thread
        return withContext(Dispatchers.IO) {
            val contentResolver = context.contentResolver
            val inputStream = contentResolver.openInputStream(uri)
                ?: throw Exception("Failed to open input stream from URI")

            val fileBytes = inputStream.readBytes()
            inputStream.close()

            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file", "image.jpg",
                    fileBytes.toRequestBody("image/*".toMediaTypeOrNull())
                )
                .addFormDataPart("upload_preset", uploadPreset)
                .build()

            val request = Request.Builder()
                .url(cloudinaryUrl)
                .post(requestBody)
                .build()

            val response = httpClient.newCall(request).execute()

            if (!response.isSuccessful) {
                throw Exception("Upload Failed: ${response.message}")
            }

            val responseBody = response.body?.string()
                ?: throw Exception("Upload failed: Empty response body")

            // Use Regex to safely extract the secure_url
            val secureUrl = Regex("\"secure_url\"\\s*:\\s*\"(.*?)\"")
                .find(responseBody)?.groupValues?.get(1)

            secureUrl ?: throw Exception("Failed to extract image URL from response")
        }
    }
}