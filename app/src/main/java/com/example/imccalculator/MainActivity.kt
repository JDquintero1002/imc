package com.example.imccalculator

import android.app.Activity
import android.os.Binder
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.imccalculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btncalcular.setOnClickListener {
            val altura= binding.edaltura.text.toString().toDouble()
            val peso = binding.edpeso.text.toString().toDouble()
            val imc = Imc(altura,peso)
            val getresDiagnostico = imc.diagnostico()

            Toast.makeText(this, getresDiagnostico, Toast.LENGTH_SHORT).show()
        }
    }
}