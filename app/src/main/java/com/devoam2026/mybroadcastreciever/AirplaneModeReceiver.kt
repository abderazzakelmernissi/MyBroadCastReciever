package com.devoam2026.mybroadcastreciever

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

// Étendre BroadcastReceiver est OBLIGATOIRE
class AirplaneModeReceiver : BroadcastReceiver() {

    // Cette méthode est appelée automatiquement par Android
    @Override
    override fun onReceive(context: Context, intent: Intent) {

        // Vérifions si le mode avion est activé ou désactivé
        val isAirplaneModeOn = intent.getBooleanExtra(
            "state", false
        )

        if (isAirplaneModeOn) {
            Toast.makeText(
                context,
                "✈️ Mode avion activé",
                Toast.LENGTH_LONG
            ).show()
        } else {
            Toast.makeText(
                context,
                "📶 Mode avion désactivé",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
