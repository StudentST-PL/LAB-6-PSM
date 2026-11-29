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
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.example.lab_6_psm.ui.theme.Lab6PSMTheme
import kotlinx.coroutines.delay
import java.time.ZoneId
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class TimeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifecycleTag", "TimeActivity: onCreate")

        val receivedZones = intent.getStringArrayListExtra(EXTRA_ZONES) ?: emptyList()

        enableEdgeToEdge()
        setContent {
            Lab6PSMTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ClockScreen(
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
fun ClockScreen(
    zones: List<String>,
    modifier: Modifier = Modifier
) {
    var now by remember { mutableStateOf(ZonedDateTime.now()) }
    val lifecycleOwner = LocalLifecycleOwner.current

    val timeFormatter = remember { DateTimeFormatter.ofPattern("HH:mm:ss") }
    val dateFormatter = remember {
        DateTimeFormatter.ofPattern("EEEE, d MMMM", Locale.getDefault())
    }

    LaunchedEffect(lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            while (true) {
                now = ZonedDateTime.now()
                Log.d("ClockTick", "Tick: ${now.format(timeFormatter)}")
                val millisToNextSecond = 1000L - (System.currentTimeMillis() % 1000L)
                delay(millisToNextSecond)
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "czas lokalny",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = now.format(timeFormatter),
            style = MaterialTheme.typography.displayMedium
        )
        Text(
            text = now.format(dateFormatter),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (zones.isEmpty()) {
            Text(
                text = "Brak wybranych stref",
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.weight(1f)
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(zones) { zoneIdStr ->
                    val zoneId = ZoneId.of(zoneIdStr)
                    val zonedTime = now.withZoneSameInstant(zoneId)
                    val diffHours = (zonedTime.offset.totalSeconds - now.offset.totalSeconds) / 3600
                    val diffLabel = when {
                        diffHours == 0 -> "ten sam czas"
                        diffHours > 0 -> "+$diffHours h"
                        else -> "$diffHours h"
                    }

                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = getCityName(zoneIdStr),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Text(
                                    text = zoneIdStr,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = zonedTime.format(timeFormatter),
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(
                                    text = diffLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }
            }
        }

        Text(
            text = "odświeżane co sekundę",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.Start)
                .padding(top = 8.dp)
        )
    }
}