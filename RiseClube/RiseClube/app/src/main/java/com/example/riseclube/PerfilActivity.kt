package com.example.riseclube

import android.content.Intent
import android.os.Bundle
import android.widget.Button // IMPORTANTE: Adicione esta linha
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class PerfilActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil)

        // 1. Configurar o Menu Inferior
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)
        bottomNav.selectedItemId = R.id.nav_perfil

        // 2. Configurar o Botão Sair
        val btnSair = findViewById<Button>(R.id.btnSair)
        btnSair.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finishAffinity() // Fecha o app e volta para o login
        }

        // 3. Cliques do Menu
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_inicio -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_treinos -> {
                    startActivity(Intent(this, TreinosActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_comunidade -> {
                    startActivity(Intent(this, ComunidadeActivity::class.java))
                    finish()
                    true
                }
                else -> true
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        // Ao clicar no botão de voltar do celular, ele retorna para o início
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}