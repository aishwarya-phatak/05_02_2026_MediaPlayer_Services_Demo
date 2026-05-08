package com.example.a05_02_2026_mediaservices_demo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.a05_02_2026_mediaservices_demo.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    lateinit var activityMainBinding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        activityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(activityMainBinding.root)

        activityMainBinding.btnStartService.setOnClickListener{
            val intent = Intent(this, MediaPlayerService::class.java)
            intent.putExtra("file_path",activityMainBinding.edtFilePath.text.toString())

            startService(intent)


//            /storage/emulated/0/Music/_Chand_Taretod_Lau_Mp3_Yes_Boss_Ringtone_(by Fringster.com).mp3
        }
    }
}