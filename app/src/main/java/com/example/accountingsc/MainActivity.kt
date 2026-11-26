package com.example.accountingsc

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.accountingsc.data.AccountingDb
import com.example.accountingsc.ui.ConsultasActivity
import com.example.accountingsc.ui.CuentasActivity
import com.example.accountingsc.ui.MovimientosActivity
import com.example.accountingsc.util.BalanceCalculator

class MainActivity : AppCompatActivity() {

    private lateinit var db: AccountingDb

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        db = AccountingDb(this)

        Toast.makeText(this, "¡Bienvenido a Accounting.SC!", Toast.LENGTH_LONG).show()

        findViewById<Button>(R.id.btnCuentas).setOnClickListener {
            startActivity(Intent(this, CuentasActivity::class.java))
        }
        findViewById<Button>(R.id.btnMovimientos).setOnClickListener {
            startActivity(Intent(this, MovimientosActivity::class.java))
        }
        findViewById<Button>(R.id.btnConsultas).setOnClickListener {
            startActivity(Intent(this, ConsultasActivity::class.java))
        }
        findViewById<Button>(R.id.btnBaseDatos).setOnClickListener {
            Toast.makeText(this, "Base de datos local: accounting_sc.db (SQLite)", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        actualizarResumen()
    }

    private fun actualizarResumen() {
        val movs = db.listarMovimientos()
        findViewById<TextView>(R.id.tvSaldo).text = BalanceCalculator.moneda(BalanceCalculator.saldo(movs))
        findViewById<TextView>(R.id.tvIngresos).text = BalanceCalculator.moneda(BalanceCalculator.totalIngresos(movs))
        findViewById<TextView>(R.id.tvEgresos).text = BalanceCalculator.moneda(BalanceCalculator.totalEgresos(movs))
    }
}