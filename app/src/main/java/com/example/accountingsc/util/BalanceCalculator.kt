package com.example.accountingsc.util

import com.example.accountingsc.model.Movimiento
import com.example.accountingsc.model.TipoMovimiento
import java.text.NumberFormat
import java.util.Locale

/** Lógica de negocio pura (sin Android): fácil de probar con pruebas unitarias. */
object BalanceCalculator {
    fun totalIngresos(movs: List<Movimiento>): Double =
        movs.filter { it.tipo == TipoMovimiento.INGRESO }.sumOf { it.monto }

    fun totalEgresos(movs: List<Movimiento>): Double =
        movs.filter { it.tipo == TipoMovimiento.EGRESO }.sumOf { it.monto }

    fun saldo(movs: List<Movimiento>): Double = totalIngresos(movs) - totalEgresos(movs)

    fun moneda(valor: Double): String =
        NumberFormat.getCurrencyInstance(Locale("es", "CO")).format(valor)
}