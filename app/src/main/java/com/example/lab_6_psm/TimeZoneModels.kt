package com.example.lab_6_psm

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
// --- STAŁE ---

const val EXTRA_ZONES = "com.example.lab_6_psm.EXTRA_ZONES"

// --- KLUCZE NAWIGACJI ---

@Serializable
data object ZoneSelectionKey : NavKey

@Serializable
data class ClockKey(val zones: List<String>) : NavKey

// --- MODELE I DANE ---

data class TimeZoneOption(
    val city: String,
    val zoneId: String
)

val availableZones = listOf(
    TimeZoneOption("Warsaw", "Europe/Warsaw"),
    TimeZoneOption("New York", "America/New_York"),
    TimeZoneOption("Tokyo", "Asia/Tokyo"),
    TimeZoneOption("Sydney", "Australia/Sydney"),
    TimeZoneOption("Sao Paulo", "America/Sao_Paulo"),
    TimeZoneOption("Cairo", "Africa/Cairo")
)

fun getCityName(zoneId: String): String {
    return availableZones.find { it.zoneId == zoneId }?.city
        ?: zoneId.substringAfterLast("/").replace("_", " ")
}