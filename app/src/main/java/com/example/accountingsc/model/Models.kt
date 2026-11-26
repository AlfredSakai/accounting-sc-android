package com.example.accountingsc.model

object TipoMovimiento {
    const val INGRESO = "INGRESO"
    const val EGRESO = "EGRESO"
}

data class Cuenta(val id: Long, val nombre: String, val tipo: String)

data class Movimiento(
    val id: Long,
    val cuentaId: Long,
    val tipo: String,
    val monto: Double,
    val descripcion: String,
    val fecha: String
)