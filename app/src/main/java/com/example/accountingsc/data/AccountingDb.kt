package com.example.accountingsc.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.accountingsc.model.Cuenta
import com.example.accountingsc.model.Movimiento
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Capa de datos: base SQLite local de Accounting.SC (cuentas y movimientos). */
class AccountingDb(context: Context) :
    SQLiteOpenHelper(context, "accounting_sc.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE cuentas (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nombre TEXT NOT NULL, tipo TEXT NOT NULL)"
        )
        db.execSQL(
            "CREATE TABLE movimientos (id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "cuenta_id INTEGER NOT NULL, tipo TEXT NOT NULL, monto REAL NOT NULL, " +
                    "descripcion TEXT, fecha TEXT NOT NULL, " +
                    "FOREIGN KEY(cuenta_id) REFERENCES cuentas(id))"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS movimientos")
        db.execSQL("DROP TABLE IF EXISTS cuentas")
        onCreate(db)
    }

    fun insertarCuenta(nombre: String, tipo: String): Long {
        val valores = ContentValues().apply {
            put("nombre", nombre)
            put("tipo", tipo)
        }
        return writableDatabase.insert("cuentas", null, valores)
    }

    fun listarCuentas(): List<Cuenta> {
        val lista = mutableListOf<Cuenta>()
        readableDatabase.rawQuery("SELECT id, nombre, tipo FROM cuentas ORDER BY nombre", null).use { c ->
            while (c.moveToNext()) {
                lista.add(Cuenta(c.getLong(0), c.getString(1), c.getString(2)))
            }
        }
        return lista
    }

    fun insertarMovimiento(cuentaId: Long, tipo: String, monto: Double, descripcion: String): Long {
        val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
        val valores = ContentValues().apply {
            put("cuenta_id", cuentaId)
            put("tipo", tipo)
            put("monto", monto)
            put("descripcion", descripcion)
            put("fecha", fecha)
        }
        return writableDatabase.insert("movimientos", null, valores)
    }

    /** Si cuentaId es null devuelve los movimientos de todas las cuentas. */
    fun listarMovimientos(cuentaId: Long? = null): List<Movimiento> {
        val lista = mutableListOf<Movimiento>()
        val sql = "SELECT id, cuenta_id, tipo, monto, descripcion, fecha FROM movimientos " +
                (if (cuentaId != null) "WHERE cuenta_id = ? " else "") + "ORDER BY id DESC"
        val args = if (cuentaId != null) arrayOf(cuentaId.toString()) else null
        readableDatabase.rawQuery(sql, args).use { c ->
            while (c.moveToNext()) {
                lista.add(
                    Movimiento(
                        c.getLong(0), c.getLong(1), c.getString(2),
                        c.getDouble(3), c.getString(4) ?: "", c.getString(5)
                    )
                )
            }
        }
        return lista
    }
}
