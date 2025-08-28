package com.example.brickbyte.ui.theme.screens.Tenant

import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.brickbyte.navigation.ROUTE_TENANT_DASHBOARD
import com.example.brickbyte.viewmodel.AuthViewModel


@Composable
fun logoutScreen(
    navController: NavController,
    context: Context,
    authViewModel: AuthViewModel
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Are you sure you want to log out")
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                authViewModel.logout(navController, context)
            }
        ) {
            Text("Log Out", color = Color.Red, fontSize = 40.sp)
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                navController.navigate(ROUTE_TENANT_DASHBOARD)
            }
        ) {
            Text("No")
        }
    }
}
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun LogOutPreview(){
//    logoutScreen(rememberNavController())
//}