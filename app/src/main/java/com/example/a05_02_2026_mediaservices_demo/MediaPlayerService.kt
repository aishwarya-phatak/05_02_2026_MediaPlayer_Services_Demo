package com.example.a05_02_2026_mediaservices_demo

import android.annotation.SuppressLint
import android.app.Service
import android.content.Intent
import android.media.MediaPlayer
import android.net.Uri
import android.os.Build
import android.os.IBinder
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.net.toUri

class MediaPlayerService : Service() {

    override fun onCreate() {
        super.onCreate()
        Toast.makeText(
            this,
            "onCreate Method oF Service",
            Toast.LENGTH_LONG
        )
            .show()
    }

    @RequiresApi(Build.VERSION_CODES.UPSIDE_DOWN_CAKE)
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent != null) {
            val filePath = intent.getStringExtra("file_path")
            val uri = Uri.parse(filePath)

            Log.e("tag","$filePath --- $flags  --- $startId")

            val mediaPlayer = MediaPlayer.create(this, uri)
            mediaPlayer.isLooping = true
            mediaPlayer.start()
        }
        return START_STICKY
    }


    override fun onBind(intent: Intent?): IBinder? {
        Toast.makeText(
            this,
            "onBind Method Called",
            Toast.LENGTH_LONG
        )
            .show()

        return null
    }

    override fun onDestroy() {
        super.onDestroy()

        Toast.makeText(this, "on Destroy method called", Toast.LENGTH_LONG).show()
    }
}