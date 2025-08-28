package com.example.brickbyte.ui.theme.screens.landlord

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.brickbyte.R
import com.example.brickbyte.navigation.ROUTE_ADD_TENANTS
import com.example.brickbyte.navigation.ROUTE_LANDLORD_DASHBOARD
import com.example.brickbyte.navigation.ROUTE_LOGOUT_SCREEN
import com.example.brickbyte.navigation.ROUTE_TENANT_DASHBOARD

import com.example.brickbyte.navigation.ROUTE_VIEWTENANTS

@Composable
fun LandlordDashboard(navController: NavController) {
    val DarkBlue = Color(0xFF0D47A1)
    val selectedItem = remember { mutableStateOf(0) }
    val context = LocalContext.current
    Scaffold(bottomBar = {
        NavigationBar (
            containerColor = Color.White,
            contentColor = Color.White
        ){
            NavigationBarItem(selected = selectedItem.value ==0,
                onClick = {selectedItem.value=0
                    navController.navigate(ROUTE_LANDLORD_DASHBOARD)},
                icon = { Icon(Icons.Filled.Home, contentDescription = "Home")},
                label = { Text("Home", color = Color.Blue)},
            )
            NavigationBarItem(selected = selectedItem.value ==0,
                onClick = {selectedItem.value=0
                    navController.navigate(ROUTE_LOGOUT_SCREEN)},
                icon = { Icon(Icons.Filled.ExitToApp, contentDescription = " Log Out")},
                label = { Text("Log Out", color = Color.Blue)},
            )
        }
    }
    )

    {innerPadding->
        Box(modifier = Modifier.fillMaxSize().background(color = Color.Black))
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkBlue)
                .padding(innerPadding)
        ) {
            // HEADER ROW
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(DarkBlue)
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "Welcome Back. ",
                        fontSize = 20.sp,
                        color = Color.White,
                        fontWeight = FontWeight.W600,
                        fontFamily = FontFamily.SansSerif
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "Apartment Name",
                        fontSize = 15.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily.Serif
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

            }
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(color = DarkBlue) // background for content
                    .padding(16.dp)
            ) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(134.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)){
                            Text("TOTAL RENT COLLECTED",
                                textAlign = TextAlign.Justify,
                                modifier = Modifier.align(Alignment.Start),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.padding(2.dp))
                            Text("Ksh 500,781.67",
                                textAlign = TextAlign.Justify,
                                modifier = Modifier.align(Alignment.Start),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.size(40.dp))
                }

                item {
                    Card ( modifier = Modifier
                        .fillMaxWidth()
                        .height(134.dp),
                        shape = RoundedCornerShape(16.dp)){
                        Column (modifier = Modifier.padding(20.dp)){
                            Text("Announcements",
                                textAlign = TextAlign.Center,
                                modifier = Modifier.align(Alignment.Start),
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold,
                                textDecoration = TextDecoration.Underline)
                            Spacer(modifier = Modifier.size(10.dp))
                            Text("1.TRASH PICKUP EVERY THURSDAY",
                                textAlign = TextAlign.Justify,
                                modifier = Modifier.align(Alignment.Start),
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Normal,
                                color = Color.Gray)
                        }
                    }
                    Spacer(modifier = Modifier.size(40.dp))
                }
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start // or .Start, .End, etc
                    ) {
                        Card(
                            modifier = Modifier
                                .width(170.dp)
                                .height(100.dp)
                                .clickable { navController.navigate(ROUTE_ADD_TENANTS) },
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_add_tenant),
                                    contentDescription = "Pay Rent Icon",
                                    modifier = Modifier.size(40.dp),
                                    tint = Color.Blue
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "Add Tenant",
                                    textAlign = TextAlign.Center,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.SansSerif,
                                    color = Color.Blue
                                )
                            }
                        }


                        Spacer(modifier = Modifier.weight(1f))
                        Card(
                            modifier = Modifier
                                .width(170.dp)
                                .height(100.dp)
                                .clickable {navController.navigate(ROUTE_VIEWTENANTS)},
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(10.dp),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    painter = painterResource(id = R.drawable.ic_view_tenants),
                                    contentDescription = "Maintenance Icon",
                                    modifier = Modifier.size(40.dp),
                                    tint = Color.Blue
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "View Tenants",
                                    textAlign = TextAlign.Center,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.SansSerif,
                                    color = Color.Blue
                                )
                            }

                        }
                    }
//                Spacer(modifier = Modifier.height(20.dp))
//                Card (modifier = Modifier.fillMaxWidth().
//                width(400.dp).
//                clickable {  }.
//                height(100.dp),
//                    shape = RoundedCornerShape(20.dp)){
//                    Column (
//                        modifier = Modifier.
//                        fillMaxSize().
//                        padding(10.dp),
//                        verticalArrangement = Arrangement.Center,
//                        horizontalAlignment = Alignment.CenterHorizontally
//                    ){
//                        Icon(
//                            painter = painterResource(id = R.drawable.ic_notices),
//                            contentDescription = "Maintenance Icon",
//                            modifier = Modifier.size(40.dp),
//                            tint = Color.Blue)
//                        Text("Notices",
//                            textAlign = TextAlign.Center,
//                            fontSize = 20.sp,
//                            fontFamily = FontFamily.SansSerif,
//                            color = Color.Blue,
//                            fontWeight = FontWeight.Bold
//                            )
//                    }
//                }
                }
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LandlordDashboardPreview() {
    LandlordDashboard(rememberNavController())
}