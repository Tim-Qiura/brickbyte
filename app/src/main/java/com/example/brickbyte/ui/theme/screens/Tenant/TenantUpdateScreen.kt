package com.example.brickbyte.ui.theme.screens.Tenant

import android.annotation.SuppressLint
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.brickbyte.R
import com.example.brickbyte.models.Tenant
import com.example.brickbyte.navigation.ROUTE_TENANT_DASHBOARD
import com.example.bruh.data.TenantViewModel
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.tasks.await

@SuppressLint("UnusedContentLambdaTargetStateParameter")
@Composable
fun UpdateTenantsScreen(navController: NavController, tenantId: String) {
    val tenantViewModel: TenantViewModel = viewModel()
    val context = LocalContext.current
    val DarkBlue = Color(0xFF0D47A1)
    // 🔹 State for tenant object
    var tenant by remember { mutableStateOf<Tenant?>(null) }
    var loading by remember { mutableStateOf(true) }

    // 🔹 Fetch tenant data on screen load
    LaunchedEffect(tenantId) {
        try {
            val ref = FirebaseDatabase.getInstance().getReference("Tenants").child(tenantId)
            val snapshot = ref.get().await()
            tenant = snapshot.getValue(Tenant::class.java)?.apply { id = tenantId }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            loading = false
        }
    }

    // 🔹 Show loading until tenant fetched
    if (loading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    // 🔹 Prefilled form values
    var fullname by rememberSaveable { mutableStateOf(tenant?.fullname ?: "") }
    var apartmentname by rememberSaveable { mutableStateOf(tenant?.apartmentname ?: "") }
    var phonenumber by rememberSaveable { mutableStateOf(tenant?.phonenumber ?: "") }
    var email by rememberSaveable { mutableStateOf(tenant?.email ?: "") }

    // 🔹 Image selection
    val imageUri = rememberSaveable { mutableStateOf<Uri?>(null) }
    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { imageUri.value = it }
    }

    // 🔹 UI (untouched styles)
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = DarkBlue)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // Title
            item {
                Text(
                    text = "Add Tenants Here",
                    fontSize = 40.sp,
                    fontFamily = FontFamily.SansSerif,
                    fontStyle = FontStyle.Italic,
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(5.dp)
                )
            }

            // Profile image
            item {
                Card(
                    shape = CircleShape,
                    modifier = Modifier
                        .padding(10.dp)
                        .size(200.dp)
                        .clickable { launcher.launch("image/*") }
                ) {
                    AsyncImage(
                        model = imageUri.value ?: tenant?.imageUrl ?: R.drawable.ic_person,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.size(200.dp)
                    )
                }
            }

            item {
                Text(
                    "Upload Tenants Picture",
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontStyle = FontStyle.Italic,
                    textDecoration = TextDecoration.Underline,
                    fontSize = 20.sp
                )
            }

            // Full name
            item {
                OutlinedTextField(
                    value = fullname,
                    onValueChange = { fullname = it },
                    label = { Text("Enter your Full Name") },
                    placeholder = { Text("Please enter your Full Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Person icon") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth(0.8f)
                )
            }

            // Apartment name
            item {
                OutlinedTextField(
                    value = apartmentname,
                    onValueChange = { apartmentname = it },
                    label = { Text("Apartment of Residence") },
                    placeholder = { Text("Enter Apartment Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Apartment icon") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth(0.8f)
                )
            }

            // Phone number
            item {
                OutlinedTextField(
                    value = phonenumber,
                    onValueChange = { phonenumber = it },
                    label = { Text("Phone Number") },
                    placeholder = { Text("Enter Phone Number") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Phone icon") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth(0.8f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
                )
            }

            // Email
            item {
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    placeholder = { Text("Enter email") },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email icon") },
                    textStyle = TextStyle(color = Color.White),
                    modifier = Modifier.fillMaxWidth(0.8f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(onClick = { navController.navigate(ROUTE_TENANT_DASHBOARD) }) {
                        Text(text = "GO BACK")
                    }
                    Button(onClick = {
                        tenantViewModel.updateTenant(
                            tenantId = tenantId,
                            imageUri = imageUri.value,
                            fullname = fullname,
                            apartmentname = apartmentname,
                            email = email,
                            phonenumber = phonenumber,
                            context = context,
                            navController = navController
                        )
                    }) {
                        Text(text = "SAVE TENANT")
                    }
                }
            }
        }
    }
}
