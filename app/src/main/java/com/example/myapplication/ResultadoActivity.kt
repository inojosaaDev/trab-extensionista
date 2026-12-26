package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import java.util.Locale
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class ResultadoActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CUSTO_TOTAL = "CUSTO_TOTAL"
    }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_resultado)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)


        val valorTotal = intent.getDoubleExtra(EXTRA_CUSTO_TOTAL, 0.0)
        val precoPorLitro = intent.getDoubleExtra(Extras.PRECO_LITRO, 0.0)
        val consumoPorLitro = intent.getDoubleExtra(Extras.CONSUMO_LITRO, 0.0)
        val distanciaTotal = intent.getDoubleExtra(Extras.DISTANCIA, 0.0)

        val tvPrecoViagem = findViewById<TextView>(R.id.tvPrecoViagem)
        val tvPrecoLitro = findViewById<TextView>(R.id.tvResultadoPreco)
        val tvConsumoLitro = findViewById<TextView>(R.id.tvResultadoConsumo)
        val tvDistancia = findViewById<TextView>(R.id.tvResultadoDistancia)
        val btnResultadoNovo = findViewById<Button>(R.id.btnResultadoNovo)

        val br = Locale("pt", "BR")
        tvPrecoViagem.text = String.format(br, "R$ %.2f", valorTotal)
        tvPrecoLitro.text = String.format(br, "R$ %.2f", precoPorLitro)
        tvConsumoLitro.text = String.format(br, "%.1f km/l", consumoPorLitro)
        tvDistancia.text = String.format(br, "%.1f km", distanciaTotal)

        btnResultadoNovo.setOnClickListener {
            // Volta ao início limpando as telas anteriores da pilha
            val intent = Intent(this, MainActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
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