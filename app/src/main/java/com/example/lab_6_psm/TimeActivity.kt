package com.example.lab_6_psm

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab_6_psm.ui.theme.Lab6PSMTheme

class TimeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifecycleTag", "TimeActivity: onCreate")

        val receivedZones = intent.getStringArrayListExtra(EXTRA_ZONES) ?: emptyList()

        enableEdgeToEdge()
        setContent {
            Lab6PSMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SelectedZonesPreviewScreen(
                        zones = receivedZones,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    // --- CYKL ŻYCIA AKTYWNOŚCI ---

    override fun onStart() {
        super.onStart()
        Log.d("LifecycleTag", "TimeActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifecycleTag", "TimeActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifecycleTag", "TimeActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifecycleTag", "TimeActivity: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LifecycleTag", "TimeActivity: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifecycleTag", "TimeActivity: onDestroy")
    }
}

// --- KOMPONENTY UI ---

@Composable
fun SelectedZonesPreviewScreen(
    zones: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Wybrane strefy",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (zones.isEmpty()) {
            Text(
                text = "Brak wybranych stref",
                style = MaterialTheme.typography.bodyLarge
            )
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(zones) { zoneId ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = zoneId,
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
            }
        }
    }
}