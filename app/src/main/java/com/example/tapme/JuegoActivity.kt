package com.example.tapme

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.tapme.databinding.ActivityJuegoBinding

class JuegoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityJuegoBinding
    private var segundos = 11
    private var taps = 0
    private var activo = false
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_juego)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nombre = intent.getStringExtra("nombre")

        binding = ActivityJuegoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.nombre.text = "Tú puedes, $nombre"
        iniciarTemporizador()
        binding.btn2.setOnClickListener {
            taps+=1
            binding.btn2.text = taps.toString()
        }
    }
    private fun iniciarTemporizador() {
        activo = true
        handler.post(object : Runnable {
            override fun run() {
                if (activo && segundos > 0) {
                    segundos--
                    binding.tiempo.text = segundos.toString()
                    handler.postDelayed(this, 1000)
                }else{
                    activo = false
                    val intent = Intent(this@JuegoActivity, StatsActivity::class.java)
                    intent.putExtra("taps", taps.toString())
                    startActivity(intent)
                    finish()
                }
            }
        })
    }
}