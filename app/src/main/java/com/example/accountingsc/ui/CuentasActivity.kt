package com.example.accountingsc.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.accountingsc.R
import com.example.accountingsc.data.AccountingDb

/** Módulo 1: gestión de cuentas. */
class CuentasActivity : AppCompatActivity() {

    private lateinit var db: AccountingDb
    private lateinit var lista: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cuentas)
        title = "Cuentas"
        db = AccountingDb(this)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val spTipo = findViewById<Spinner>(R.id.spTipo)
        lista = findViewById(R.id.lvCuentas)

        spTipo.adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_dropdown_item, listOf("Caja", "Banco", "Ahorros")
        )

        findViewById<Button>(R.id.btnGuardar).setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            if (nombre.isEmpty()) {
                Toast.makeText(this, "Escribe el nombre de la cuenta", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            db.insertarCuenta(nombre, spTipo.selectedItem.toString())
            etNombre.text.clear()
            cargar()
            Toast.makeText(this, "Cuenta guardada", Toast.LENGTH_SHORT).show()
        }
        cargar()
    }

    private fun cargar() {
        val items = db.listarCuentas().map { "${it.nombre} (${it.tipo})" }
        lista.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, items)
    }
}