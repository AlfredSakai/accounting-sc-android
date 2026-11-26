package com.example.accountingsc

import com.example.accountingsc.model.Movimiento
import com.example.accountingsc.model.TipoMovimiento
import com.example.accountingsc.util.BalanceCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class BalanceCalculatorTest {

    private val movs = listOf(
        Movimiento(1, 1, TipoMovimiento.INGRESO, 1000.0, "Venta", "2026-11-25"),
        Movimiento(2, 1, TipoMovimiento.INGRESO, 500.0, "Abono", "2026-11-25"),
        Movimiento(3, 1, TipoMovimiento.EGRESO, 300.0, "Compra", "2026-11-25")
    )

    @Test
    fun totalIngresos_suma_solo_ingresos() {
        assertEquals(1500.0, BalanceCalculator.totalIngresos(movs), 0.001)
    }

    @Test
    fun totalEgresos_suma_solo_egresos() {
        assertEquals(300.0, BalanceCalculator.totalEgresos(movs), 0.001)
    }

    @Test
    fun saldo_es_ingresos_menos_egresos() {
        assertEquals(1200.0, BalanceCalculator.saldo(movs), 0.001)
    }

    @Test
    fun saldo_sin_movimientos_es_cero() {
        assertEquals(0.0, BalanceCalculator.saldo(emptyList()), 0.001)
    }
}