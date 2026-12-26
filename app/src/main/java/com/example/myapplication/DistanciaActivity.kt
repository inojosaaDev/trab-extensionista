package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class DistanciaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_distancia)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Recuperar dados tela anterior
        //FindViewById
        //Fazer calculo
        //Passar todos os dados para a proxima tela

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_distancia_ate_destino)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val precoCombustivel = intent.getDoubleExtra(Extras.PRECO_LITRO, 0.0)
        val consumoPorLitro = intent.getDoubleExtra(Extras.CONSUMO_LITRO, 0.0)

        val edtDistancia = findViewById<EditText>(R.id.edtDistancia)
        val btnDistanciaCalcular = findViewById<Button>(R.id.btnDistanciaCalcular)

        btnDistanciaCalcular.setOnClickListener {
            val distancia = edtDistancia.text.toString().toDoubleBR()
            if (distancia == null || distancia <= 0) {
                edtDistancia.error = "Informe uma distância maior que zero"
                return@setOnClickListener
            }
            if (consumoPorLitro <= 0) {
                edtDistancia.error = "Consumo inválido, volte e informe novamente"
                return@setOnClickListener
            }

            // Litros necessários e custo total (tudo em Double, sem truncar)
            val litrosNecessarios = distancia / consumoPorLitro
            val custoTotal = litrosNecessarios * precoCombustivel

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra(Extras.PRECO_LITRO, precoCombustivel)
            intent.putExtra(Extras.CONSUMO_LITRO, consumoPorLitro)
            intent.putExtra(Extras.DISTANCIA, distancia)
            intent.putExtra(ResultadoActivity.EXTRA_CUSTO_TOTAL, custoTotal)
            startActivity(intent)
        }

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}