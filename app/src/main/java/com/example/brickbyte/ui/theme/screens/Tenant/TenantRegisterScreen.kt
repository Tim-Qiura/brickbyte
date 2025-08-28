//package com.example.brickbyte.ui.theme.screens.Tenant
//
//import android.net.Uri
//import android.widget.Toast
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Email
//import androidx.compose.material.icons.filled.Lock
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.Card
//import androidx.compose.material3.Icon
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.saveable.rememberSaveable
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.TextStyle
//import androidx.compose.ui.text.font.FontFamily
//import androidx.compose.ui.text.font.FontStyle
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.text.style.TextDecoration
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavController
//import androidx.navigation.compose.rememberNavController
//import coil.compose.AsyncImage
//import com.example.brickbyte.R
//
//import com.example.brickbyte.navigation.ROUTE_TENANT_LOGIN_SCREEN
//import com.example.brickbyte.viewmodel.AuthViewModel
//
//@Composable
//fun TenantRegisterScreen(navController: NavController) {
//    var fullname by remember { mutableStateOf("") }
//    var apartmentname by remember { mutableStateOf("") }
//    var phonenumber by remember { mutableStateOf("") }
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    var confirm_password by remember { mutableStateOf("") }
//    val imageUri = rememberSaveable { mutableStateOf<Uri?>(null) }
//
//    // Launcher for selecting image
//    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
//        uri?.let { imageUri.value = it }
//    }
//
//    val context = LocalContext.current
//    val authViewModel: AuthViewModel = viewModel()
//
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(color = Color.Blue)
//    ) {
//        LazyColumn(
//            modifier = Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally,
//        ) {
//            // Title
//            item {
//                Text(
//                    text = "Register Here",
//                    fontSize = 40.sp,
//                    fontFamily = FontFamily.SansSerif,
//                    fontStyle = FontStyle.Italic,
//                    color = Color.White,
//                    textAlign = TextAlign.Center,
//                    modifier = Modifier
//                        .fillMaxWidth()
//                        .padding(5.dp)
//                )
//            }
//
//            // Profile image
//            item {
//                Card(
//                    shape = CircleShape,
//                    modifier = Modifier
//                        .padding(10.dp)
//                        .size(200.dp)
//                        .clickable { launcher.launch("image/*") } // ✅ click card
//                ) {
//                    AsyncImage(
//                        model = imageUri.value ?: R.drawable.ic_person,
//                        contentDescription = null,
//                        contentScale = ContentScale.Crop,
//                        modifier = Modifier.size(200.dp)
//                    )
//                }
//            }
//
//            item {
//                Text(
//                    "Upload Your Picture",
//                    color = Color.White,
//                    fontWeight = FontWeight.SemiBold,
//                    fontStyle = FontStyle.Italic,
//                    textDecoration = TextDecoration.Underline,
//                    fontSize = 20.sp
//                )
//            }
//
//            // Full name
//            item {
//                OutlinedTextField(
//                    value = fullname,
//                    onValueChange = { fullname = it },
//                    label = { Text("Enter your Full Name") },
//                    placeholder = { Text("Please enter your Full Name") },
//                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Person icon") },
//                    textStyle = TextStyle(color = Color.White),
//                    modifier = Modifier.fillMaxWidth(0.8f)
//                )
//            }
//
//
//            item {
//                OutlinedTextField(
//                    value = apartmentname,
//                    onValueChange = { apartmentname = it },
//                    label = { Text("Apartment of Residence") },
//                    placeholder = { Text("Enter Apartment Name") },
//                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Apartment icon") },
//                    textStyle = TextStyle(color = Color.White),
//                    modifier = Modifier.fillMaxWidth(0.8f)
//                )
//            }
//
//
//            item {
//                OutlinedTextField(
//                    value = phonenumber,
//                    onValueChange = { phonenumber = it },
//                    label = { Text("Phone Number") },
//                    placeholder = { Text("Enter Phone Number") },
//                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Phone icon") },
//                    textStyle = TextStyle(color = Color.White),
//                    modifier = Modifier.fillMaxWidth(0.8f),
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
//                )
//            }
//
//            // Email
//            item {
//                OutlinedTextField(
//                    value = email,
//                    onValueChange = { email = it },
//                    label = { Text("Email") },
//                    placeholder = { Text("Enter email") },
//                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email icon") },
//                    textStyle = TextStyle(color = Color.White),
//                    modifier = Modifier.fillMaxWidth(0.8f),
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
//                )
//            }
//
//            // Password
//            item {
//                OutlinedTextField(
//                    value = password,
//                    onValueChange = { password = it },
//                    label = { Text("Password") },
//                    placeholder = { Text("Enter password") },
//                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password icon") },
//                    textStyle = TextStyle(color = Color.White),
//                    modifier = Modifier.fillMaxWidth(0.8f),
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
//                    visualTransformation = PasswordVisualTransformation()
//                )
//            }
//
//            // Confirm password
//            item {
//                OutlinedTextField(
//                    value = confirm_password,
//                    onValueChange = { confirm_password = it },
//                    label = { Text("Confirm Password") },
//                    placeholder = { Text("Confirm your password") },
//                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Confirm Password icon") },
//                    textStyle = TextStyle(color = Color.White),
//                    modifier = Modifier.fillMaxWidth(0.8f),
//                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
//                    visualTransformation = PasswordVisualTransformation()
//                )
//                Spacer(modifier = Modifier.height(20.dp))
//            }
//
//            // Register button
//            item {
//                Button(
//                    onClick = {
//                        authViewModel.signup(
//                            fullname = fullname,
//                            email = email,
//                            password = password,
//                            confirm_password = confirm_password,
//                            phonenumber = phonenumber,
//                            apartmentname = apartmentname,
//                            imageUri = imageUri.value, // can be null if no image
//                            navController = navController,
//                            context = context
//                        )
//
//                    },
//                    modifier = Modifier
//                        .fillMaxWidth(0.8f)
//                        .height(60.dp),
//                    shape = RoundedCornerShape(15.dp),
//                    colors = ButtonDefaults.buttonColors(
//                        containerColor = Color.White,
//                        contentColor = Color.Blue
//                    )
//                ) {
//                    Text(
//                        text = "Register",
//                        fontSize = 18.sp,
//                        fontWeight = FontWeight.SemiBold,
//                        fontFamily = FontFamily.Serif
//                    )
//                }
//            }
//
//            // Login redirect
//            item {
//                Text(
//                    text = "If already registered, Login here",
//                    textDecoration = TextDecoration.Underline,
//                    fontWeight = FontWeight.SemiBold,
//                    fontStyle = FontStyle.Italic,
//                    color = Color.White,
//                    modifier = Modifier.clickable {
//                        navController.navigate(ROUTE_TENANT_LOGIN_SCREEN)
//                    }
//                )
//            }
//        }
//    }
//}
//
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun TenantRegisterPreview() {
//    TenantRegisterScreen(rememberNavController())
//}