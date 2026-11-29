package com.example.lab_6_psm

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.lab_6_psm.ui.theme.Lab6PSMTheme
import androidx.navigation3.runtime.NavKey

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifecycleTag", "MainActivity: onCreate")
        enableEdgeToEdge()
        setContent {
            Lab6PSMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WorldClockApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }

    // --- CYKL ŻYCIA AKTYWNOŚCI ---

    override fun onStart() {
        super.onStart()
        Log.d("LifecycleTag", "MainActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifecycleTag", "MainActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifecycleTag", "MainActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifecycleTag", "MainActivity: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("LifecycleTag", "MainActivity: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifecycleTag", "MainActivity: onDestroy")
    }
}

// --- NAWIGACJA ---

@Composable
fun WorldClockApp(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(ZoneSelectionKey)

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        modifier = modifier,
        entryProvider = entryProvider {
            entry<ZoneSelectionKey> {
                ZoneSelectionScreen(
                    onShowTimeClick = { selectedZones ->
                        backStack.add(ClockKey(selectedZones))
                    }
                )
            }
            entry<ClockKey> { key ->
                ClockScreen(zones = key.zones)
            }
        }
    )
}

// --- KOMPONENTY UI ---

@Composable
fun ZoneSelectionScreen(
    onShowTimeClick: (List<String>) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedZones by rememberSaveable {
        mutableStateOf(listOf("Europe/Warsaw", "America/New_York", "Asia/Tokyo"))
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Strefy czasowe",
            style = MaterialTheme.typography.headlineMedium
        )
        Text(
            text = "wybór stref do pokazania",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(availableZones) { zone ->
                val isChecked = zone.zoneId in selectedZones
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedZones = if (isChecked) {
                                selectedZones - zone.zoneId
                            } else {
                                selectedZones + zone.zoneId
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = null
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = zone.city,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = zone.zoneId,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onShowTimeClick(selectedZones) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pokaż czas")
        }
    }
}