package com.glassclock.widget

import android.content.Context
import android.graphics.Color
import android.text.format.DateFormat

data class ClockSettings(
    val glass: Boolean = true,
    val size: Int = 85,        // 10..100  (% of the widget box)
    val width: Int = 100,      // 50..200  (horizontal stretch)
    val weight: Int = 50,      // 0..100   (stroke thickness)
    val posX: Int = 50,        // 0..100   (0 = left edge, 100 = right edge)
    val posY: Int = 50,        // 0..100   (0 = top, 100 = bottom)
    val opacity: Int = 30,     // 5..90    (glass body opacity)
    val edge: Int = 70,        // 0..100   (edge light / bevel)
    val sheen: Int = 60,       // 0..100   (diagonal shine)
    val color: Int = Color.WHITE,
    val font: Int = 0,         // 0..4
    val showDate: Boolean = true,
    val is24h: Boolean = false
)

object SettingsStore {
    private const val FILE = "glass_clock_settings"

    private val KEYS = listOf(
        "glass", "size", "width", "weight", "posX", "posY",
        "opacity", "edge", "sheen", "color", "font", "date", "h24"
    )

    private fun prefs(ctx: Context) = ctx.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    /** id 0 = default settings used for newly added widgets. */
    fun load(ctx: Context, id: Int): ClockSettings {
        val p = prefs(ctx)
        val d = ClockSettings(is24h = DateFormat.is24HourFormat(ctx))
        val use = if (p.contains("${id}_size")) id else 0
        fun k(name: String) = "${use}_$name"
        return ClockSettings(
            glass = p.getBoolean(k("glass"), d.glass),
            size = p.getInt(k("size"), d.size),
            width = p.getInt(k("width"), d.width),
            weight = p.getInt(k("weight"), d.weight),
            posX = p.getInt(k("posX"), d.posX),
            posY = p.getInt(k("posY"), d.posY),
            opacity = p.getInt(k("opacity"), d.opacity),
            edge = p.getInt(k("edge"), d.edge),
            sheen = p.getInt(k("sheen"), d.sheen),
            color = p.getInt(k("color"), d.color),
            font = p.getInt(k("font"), d.font),
            showDate = p.getBoolean(k("date"), d.showDate),
            is24h = p.getBoolean(k("h24"), d.is24h)
        )
    }

    fun save(ctx: Context, id: Int, s: ClockSettings) {
        prefs(ctx).edit()
            .putBoolean("${id}_glass", s.glass)
            .putInt("${id}_size", s.size)
            .putInt("${id}_width", s.width)
            .putInt("${id}_weight", s.weight)
            .putInt("${id}_posX", s.posX)
            .putInt("${id}_posY", s.posY)
            .putInt("${id}_opacity", s.opacity)
            .putInt("${id}_edge", s.edge)
            .putInt("${id}_sheen", s.sheen)
            .putInt("${id}_color", s.color)
            .putInt("${id}_font", s.font)
            .putBoolean("${id}_date", s.showDate)
            .putBoolean("${id}_h24", s.is24h)
            .apply()
    }

    fun delete(ctx: Context, ids: IntArray) {
        val e = prefs(ctx).edit()
        for (id in ids) for (n in KEYS) e.remove("${id}_$n")
        e.apply()
    }
}
