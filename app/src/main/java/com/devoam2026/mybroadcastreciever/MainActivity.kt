package com.devoam2026.mybroadcastreciever
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val airplaneReceiver = AirplaneModeReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    override fun onStart() {
        super.onStart()
        // Enregistrer le receiver quand l'app est visible
        val filter = IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED)
        registerReceiver(airplaneReceiver, filter)
    }

    override fun onStop() {
        super.onStop()
        // TOUJOURS désinscrire pour éviter les fuites mémoire !
        unregisterReceiver(airplaneReceiver)
    }
}
