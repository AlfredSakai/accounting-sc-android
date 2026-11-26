package com.example.accountingsc.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.accountingsc.R
import com.example.accountingsc.data.AccountingDb
import com.example.accountingsc.util.BalanceCalculator

/** Módulo 3: consultas de movimientos y saldo por cuenta. */
class ConsultasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consultas)
        title = "Consultas"
        val db = AccountingDb(this)

        val cuentas = db.listarCuentas()
        val spFiltro = findViewById<Spinner>(R.id.spFiltro)
        val tvResumen = findViewById<TextView>(R.id.tvResumen)
        val lista = findViewById<ListView>(R.id.lvResultados)

        spFiltro.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_dropdown_item,
            listOf("Todas las cuentas") + cuentas.map { it.nombre }
        )

        fun consultar() {
            val pos = spFiltro.selectedItemPosition
            val cuentaId = if (pos == 0) null else cuentas[pos - 1].id
            val movs = db.listarMovimientos(cuentaId)
            tvResumen.text = "Ingresos: ${BalanceCalculator.moneda(BalanceCalculator.totalIngresos(movs))}\n" +
                    "Egresos: ${BalanceCalculator.moneda(BalanceCalculator.totalEgresos(movs))}\n" +
                    "Saldo: ${BalanceCalculator.moneda(BalanceCalculator.saldo(movs))}"
            lista.adapter = ArrayAdapter(
                this, android.R.layout.simple_list_item_1,
                movs.map { "${it.fecha} · ${it.tipo} · ${BalanceCalculator.moneda(it.monto)} · ${it.descripcion}" }
            )
        }

        findViewById<Button>(R.id.btnConsultar).setOnClickListener { consultar() }
        consultar()
    }
}