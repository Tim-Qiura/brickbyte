//package com.example.brickbyte.ui.theme.screens.Tenant
//import android.widget.Toast
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Email
//import androidx.compose.material.icons.filled.Lock
//import androidx.compose.material3.Button
//import androidx.compose.material3.ButtonDefaults
//import androidx.compose.material3.Icon
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.res.painterResource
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
//import com.example.brickbyte.R
//
//import com.example.brickbyte.navigation.ROUTE_TENANT_DASHBOARD
//import com.example.brickbyte.navigation.ROUTE_TENANT_REGISTER_SCREEN
//import com.example.brickbyte.viewmodel.AuthViewModel
//
//@Composable
//fun TenantLoginScreen(navController: NavController) {
//    var email by remember { mutableStateOf("") }
//    var password by remember { mutableStateOf("") }
//    val context = LocalContext.current
//    val authViewModel: AuthViewModel = viewModel()
//
//
//    Box(modifier = Modifier.background(color = Color.Blue).fillMaxSize()) { }
//
//    Column(
//        modifier = Modifier.fillMaxSize(),
//        verticalArrangement = Arrangement.Center,
//        horizontalAlignment = Alignment.CenterHorizontally,
//    ) {
//        Image(
//            painter = painterResource(id = R.drawable.logo),
//            contentDescription = "Image logo",
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(80.dp),
//            contentScale = ContentScale.Fit
//        )
//
//        Spacer(modifier = Modifier.height(20.dp))
//
//        Text(
//            text = "Login Here",
//            fontSize = 40.sp,
//            fontFamily = FontFamily.SansSerif,
//            fontStyle = FontStyle.Italic,
//            color = Color.White,
//            textAlign = TextAlign.Center,
//            modifier = Modifier
//                .fillMaxWidth()
//                .padding(5.dp)
//        )
//
//        OutlinedTextField(
//            value = email,
//            onValueChange = { email = it },
//            label = { Text("Enter Email", color = Color.Black) },
//            placeholder = { Text("Please enter email", color = Color.Black) },
//            leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email icon") },
//            textStyle = TextStyle(color = Color.Blue),
//            modifier = Modifier
//                .fillMaxWidth(0.8f)
//                .background(Color.LightGray),
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
//        )
//
//        OutlinedTextField(
//            value = password,
//            onValueChange = { password = it },
//            label = { Text("Password", color = Color.Black) },
//            placeholder = { Text("Please Enter Your Password", color = Color.Black) },
//            leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password icon") },
//            textStyle = TextStyle(color = Color.Blue),
//            modifier = Modifier
//                .fillMaxWidth(0.8f)
//                .background(Color.LightGray),
//            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
//            visualTransformation = PasswordVisualTransformation()
//        )
//
//        Spacer(modifier = Modifier.height(50.dp))
//
//        Button(
//            onClick = {
//                authViewModel.login(email=email,password=password,navController=navController, context = context)
//            },
//            modifier = Modifier
//                .fillMaxWidth(0.8f)
//                .height(80.dp),
//            shape = RoundedCornerShape(20.dp),
//            colors = ButtonDefaults.buttonColors(
//                containerColor = Color.White,
//                contentColor = Color.Blue,
//            )
//        ) {
//            Text(
//                "Login",
//                fontSize = 20.sp,
//                fontWeight = FontWeight.SemiBold,
//                fontFamily = FontFamily.Serif
//            )
//        }
//
//        Spacer(modifier = Modifier.padding(10.dp))
//
//        Text(
//            text = "If not registered, Register here",
//            textDecoration = TextDecoration.Underline,
//            fontWeight = FontWeight.SemiBold,
//            fontStyle = FontStyle.Italic,
//            color = Color.White,
//            modifier = Modifier.clickable {
//                navController.navigate(ROUTE_TENANT_REGISTER_SCREEN)
//            }
//        )
//    }
//}
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun TenantLoginPreview(){
//    TenantLoginScreen(rememberNavController())
//}
