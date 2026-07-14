package com.emlicame.medium_weather_app.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

/**
 * Service per la gestione della geolocalizzazione tramite il Framework Android nativo (LocationManager).
 * Questa implementazione usa esclusivamente il chip GPS del dispositivo, senza dipendenze esterne.
 */
class LocationService(private val context: Context) {

    private val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager

    /**
     * Verifica se il GPS è abilitato nelle impostazioni del dispositivo.
     */
    fun isGpsEnabled(): Boolean {
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER)
    }

    /**
     * Recupera la posizione corrente tramite il provider GPS.
     * Utilizza suspendCancellableCoroutine per integrare la logica callback-based con le Coroutine.
     */
    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): Location? {
        if (!isGpsEnabled()) return null

        return suspendCancellableCoroutine { continuation ->
            val locationListener = object : LocationListener {
                override fun onLocationChanged(location: Location) {
                    // Una volta ottenuta la posizione, interrompiamo gli aggiornamenti
                    locationManager.removeUpdates(this)
                    if (continuation.isActive) {
                        continuation.resume(location)
                    }
                }

                @Deprecated("Deprecated in Java")
                override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
                override fun onProviderEnabled(provider: String) {}
                override fun onProviderDisabled(provider: String) {
                    locationManager.removeUpdates(this)
                    if (continuation.isActive) {
                        continuation.resume(null)
                    }
                }
            }

            try {
                // Richiediamo un aggiornamento singolo dal GPS
                // Nota: Usiamo GPS_PROVIDER per aderire strettamente al requisito hardware
                locationManager.requestLocationUpdates(
                    LocationManager.GPS_PROVIDER,
                    0L,
                    0f,
                    locationListener
                )
            } catch (e: Exception) {
                if (continuation.isActive) {
                    continuation.resume(null)
                }
            }

            // Se la coroutine viene cancellata (es. l'utente chiude l'app), puliamo il listener
            continuation.invokeOnCancellation {
                locationManager.removeUpdates(locationListener)
            }
        }
    }
}
