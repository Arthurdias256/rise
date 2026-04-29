package com.example.riseclube

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textBemVindo = findViewById<TextView>(R.id.textBemVindo)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        val nomeUsuario = intent.getStringExtra("NOME_USUARIO")
        if (nomeUsuario != null) {
            textBemVindo.text = "Fala, $nomeUsuario!"
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> {
                    Toast.makeText(this, "Você já está no Início", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_treinos -> {
                    val intent = Intent(this, TreinosActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_comunidade -> {
                    val intent = Intent(this, ComunidadeActivity::class.java)
                    startActivity(intent)
                    true
                }
                R.id.nav_perfil -> {
                    // TROQUE LoginActivity POR PerfilActivity
                    val intent = Intent(this, PerfilActivity::class.java)
                    startActivity(intent)
                    // Remova o finish() aqui para o usuário conseguir voltar ao início se quiser
                    true
                }
                else -> false
            }
        }
    } // Fecha o onCreate
} // Fecha a MainActivity