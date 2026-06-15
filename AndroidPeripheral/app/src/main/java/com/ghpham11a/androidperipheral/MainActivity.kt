package com.ghpham11a.androidperipheral

import android.Manifest
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ghpham11a.androidperipheral.ui.theme.AndroidPeripheralTheme

class MainActivity : ComponentActivity() {
    private lateinit var peripheral: BlePeripheral

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        peripheral = BlePeripheral(this)
        enableEdgeToEdge()
        setContent {
            AndroidPeripheralTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PeripheralScreen(
                        peripheral = peripheral,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onStop() {
        peripheral.stop()
        super.onStop()
    }

    override fun onDestroy() {
        peripheral.stop()
        super.onDestroy()
    }
}

@Composable
fun PeripheralScreen(peripheral: BlePeripheral, modifier: Modifier = Modifier) {
    val status by peripheral.status.collectAsState()

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.all { it }) {
            peripheral.startAdvertising()
        }
    }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Hello BLE — Peripheral",
            style = MaterialTheme.typography.headlineSmall
        )
        Button(onClick = {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                permissionLauncher.launch(
                    arrayOf(
                        Manifest.permission.BLUETOOTH_ADVERTISE,
                        Manifest.permission.BLUETOOTH_CONNECT
                    )
                )
            } else {
                peripheral.startAdvertising()
            }
        }) {
            Text("Start Advertising")
        }
        Button(onClick = { peripheral.stop() }) {
            Text("Stop Advertising")
        }
        Text(text = "Status: $status")
    }
}
