package com.example.brickbyte.ui.theme.screens.Tenant

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.brickbyte.models.Tenant
import com.example.brickbyte.navigation.ROUTE_UPDATE_TENANT
import com.example.bruh.data.TenantViewModel


@Composable
fun TenantListScreen(navController: NavController){
    val tenantViewModel: TenantViewModel = viewModel()
    val tenants = tenantViewModel.tenants
    val context =  LocalContext.current
    val DarkBlue = Color(0xFF0D47A1)

    LaunchedEffect(Unit) {
        tenantViewModel.fetchTenants(context)
    }
    LazyColumn(modifier = Modifier.fillMaxSize().background(color = DarkBlue)) {
        items(tenants) { tenant->
            TenantCard(
                tenant = tenant,
                onDelete ={tenantId -> tenantViewModel.deleteTenant(tenantId, context)},
                navController)
        }
    }

}

@Composable
fun TenantCard(
    tenant: Tenant,
    onDelete:(String)-> Unit,
    navController: NavController)
{
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Confirm Deletion") },
            text = { Text("Are you sure you want to delete this patient?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                        tenant.id?.let { onDelete(it) }
                    }
                ) {
                    Text("Delete", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = {showDialog=false}) {
                    Text("Cancel")
                }
            }
        )
    }

    Card(modifier = Modifier.fillMaxWidth().padding(10.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)){
        Row (modifier = Modifier.padding(8.dp)){
            tenant.imageUrl?.let{imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = "Patient Image",
                    modifier = Modifier.size(64.dp).clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(text =  tenant.fullname?:"No name",style = MaterialTheme.typography.titleMedium)
                Text(text = "  APARTMENT NAME${tenant.apartmentname}", style = MaterialTheme.typography.bodySmall)
                Text(text = " PHONE NUMBER${tenant.phonenumber}", style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row (horizontalArrangement = Arrangement.End,
            modifier = Modifier.fillMaxWidth()){
            TextButton(onClick = {
                navController.navigate("$ROUTE_UPDATE_TENANT/${tenant.id}")

            }) {
                Text("Update", color = Color.Blue)
            }
            TextButton(onClick = {showDialog=true }) {
                Text("Delete", color = Color.Red)
            }
        }
    }
}

