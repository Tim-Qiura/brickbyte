package com.example.brickbyte.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.brickbyte.ui.theme.screens.SplashScreen

import com.example.brickbyte.ui.theme.screens.Tenant.TenantListScreen

import com.example.brickbyte.ui.theme.screens.Tenant.UpdateTenantsScreen
import com.example.brickbyte.ui.theme.screens.Tenant.addTenantsScreen
import com.example.brickbyte.ui.theme.screens.Tenant.logoutScreen
import com.example.brickbyte.ui.theme.screens.landlord.LandlordDashboard
import com.example.brickbyte.ui.theme.screens.landlord.LandlordLoginScreen
import com.example.brickbyte.ui.theme.screens.landlord.LandlordRegisterScreen
import com.example.brickbyte.ui.theme.screens.welcomeScreen.WelcomeScreen

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController(), startDestination:String= ROUTE_SPLASH){
    NavHost(navController=navController,startDestination=startDestination){
        composable(ROUTE_WELCOME_SCREEN) { WelcomeScreen(navController) }
//        composable(ROUTE_TENANT_REGISTER_SCREEN) { TenantRegisterScreen(navController) }
//        composable(ROUTE_TENANT_LOGIN_SCREEN) { TenantLoginScreen(navController)  }
        composable(
            route = "$ROUTE_UPDATE_TENANT/{tenantId}",
            arguments = listOf(navArgument("tenantId") { type = NavType.StringType })
        ) { backStackEntry ->
            val tenantId = backStackEntry.arguments?.getString("tenantId")!!
            UpdateTenantsScreen(tenantId = tenantId, navController = navController)
        }


//        composable(ROUTE_TENANT_DASHBOARD) { TenantDashboard(navController)  }
        composable(ROUTE_LOGOUT_SCREEN) {
            logoutScreen(
                navController = navController,
                context = LocalContext.current,
                authViewModel = viewModel() // this retrieves your AuthViewModel instance
            )
        }
        composable(ROUTE_LANDLORD_REGISTER) { LandlordRegisterScreen(navController) }
        composable(ROUTE_LANDLORD_LOGIN) { LandlordLoginScreen(navController) }
        composable(ROUTE_VIEWTENANTS) { TenantListScreen(navController) }
        composable(ROUTE_ADD_TENANTS) { addTenantsScreen(navController) }
        composable(ROUTE_LANDLORD_DASHBOARD) { LandlordDashboard(navController)  }
        composable(ROUTE_SPLASH) { SplashScreen{ navController.navigate(ROUTE_LANDLORD_REGISTER){popUpTo(
            ROUTE_SPLASH){inclusive=true}} }  }

    }}
