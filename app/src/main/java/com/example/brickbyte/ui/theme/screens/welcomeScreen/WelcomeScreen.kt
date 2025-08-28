package com.example.brickbyte.ui.theme.screens.welcomeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.decode.ImageSource
import com.example.brickbyte.R
import com.example.brickbyte.navigation.ROUTE_LANDLORD_REGISTER


import com.example.brickbyte.navigation.ROUTE_TENANT_REGISTER_SCREEN

@Composable
fun WelcomeScreen(navController: NavController) {
    Box(modifier = Modifier.fillMaxSize().background(color = Color.Blue)) {
        Column(
            modifier = Modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(painter = painterResource(R.drawable.logo),
                contentDescription = "App Logo"
            )
            Spacer(modifier = Modifier.padding(10.dp))
            Text("Welcome To Brick Byte",
                modifier = Modifier,
                textDecoration = TextDecoration.Underline,
                fontWeight = FontWeight.W900,
                fontSize = 30.sp,
                fontFamily = FontFamily.Serif,
                color = Color.White)
            Spacer(modifier = Modifier.padding(10.dp))
            Text("Your all in one stop for all real estate needs.",
                modifier = Modifier,
                textDecoration = TextDecoration.None,
                fontWeight = FontWeight.Bold,
                fontSize =20.sp,
                fontFamily = FontFamily.Cursive,
                color = Color.White)
            Spacer(modifier = Modifier.padding(50.dp))
            Text("Please select whether you are a Tenant or Landlord.",
                modifier = Modifier,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.White)
            Spacer(modifier = Modifier.padding(120.dp))
            Row (modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween){
                Button(onClick = {
                    navController.navigate(ROUTE_TENANT_REGISTER_SCREEN)},
                    modifier = Modifier.
                height(80.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Blue,
                    )) {
                    Text("I am a Tenant",
                        modifier = Modifier,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif)
                }
                Button(onClick = {
                    navController.navigate(ROUTE_LANDLORD_REGISTER)
                },
                    modifier = Modifier.
                    height(80.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Blue,
                    )) {
                    Text("I am Landlord",
                        modifier = Modifier,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Serif)
                }
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WelcomeScreenPreview(){
    WelcomeScreen(rememberNavController())
}