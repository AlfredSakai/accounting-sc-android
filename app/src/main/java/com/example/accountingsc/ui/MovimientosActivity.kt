package com.example.accountingsc.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.accountingsc.R
import com.example.accountingsc.data.AccountingDb
import com.example.accountingsc.model.TipoMovimiento
import com.example.accountingsc.util.BalanceCalculator

/** Módulo 2: registro de ingresos y egresos. */
class MovimientosActivity : AppCompatActivity() {

    private lateinit var db: AccountingDb
    private lateinit var lista: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movimientos)
        title = "Movimientos"
        db = AccountingDb(this)

        val cuentas = db.listarCuentas()
        if (cuentas.isEmpty()) {
            Toast.makeText(this, "Primero crea una cuenta en el módulo Cuentas", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        val spCuenta = findViewById<Spinner>(R.id.spCuenta)
        val rbIngreso = findViewById<RadioButton>(R.id.rbIngreso)
        val etMonto = findViewById<EditText>(R.id.etMonto)
        val etDescripcion = findViewById<EditText>(R.id.etDescripcion)
        lista = findViewById(R.id.lvMovimientos)

        spCuenta.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_dropdown_item, cuentas.map { it.nombre }
        )

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val monto = etMonto.text.toString().toDoubleOrNull()
            if (monto == null || monto <= 0) {
                Toast.makeText(this, "Escribe un monto válido", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val tipo = if (rbIngreso.isChecked) TipoMovimiento.INGRESO else TipoMovimiento.EGRESO
            val cuenta = cuentas[spCuenta.selectedItemPosition]
            db.insertarMovimiento(cuenta.id, tipo, monto, etDescripcion.text.toString().trim())
            etMonto.text.clear()
            etDescripcion.text.clear()
            cargar()
            Toast.makeText(this, "Movimiento guardado", Toast.LENGTH_SHORT).show()
        }
        cargar()
    }

    private fun cargar() {
        val items = db.listarMovimientos().map {
            "${it.fecha} · ${it.tipo} · ${BalanceCalculator.moneda(it.monto)} · ${it.descripcion}"
        }
        lista.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
    }
}