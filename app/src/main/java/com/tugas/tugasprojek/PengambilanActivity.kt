package com.tugas.tugasprojek

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tugas.tugasprojek.databinding.ActivityPengambilanBinding

class PengambilanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPengambilanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPengambilanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Tombol Lihat Lokasi Toko (1 TITIK SAJA)
        binding.btnLokasiToko.setOnClickListener {
            val latitude = -7.8372728
            val longitude = 110.3794345

            val uri = Uri.parse("google.navigation:q=$latitude,$longitude")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            intent.setPackage("com.google.android.apps.maps")
            startActivity(intent)
        }

        // Tombol Kembali ke Beranda
        binding.btnKembali.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}
