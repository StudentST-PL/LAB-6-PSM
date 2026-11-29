package com.example.lab_6_psm

// --- STAŁE ---

const val EXTRA_ZONES = "com.example.lab_6_psm.EXTRA_ZONES"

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