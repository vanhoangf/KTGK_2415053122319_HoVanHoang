package com.ute.a126lttd01_act85_2415053122319

import java.text.NumberFormat
import java.util.Locale

fun String.chuanHoaTen_2319() : String {
    return this.trim()
}

fun String.vietTatTen_2319() : String {
    return this.trim().split(Regex("\\s+")).filter {it.isNotEmpty()}.joinToString(""){
        it.first().uppercaseChar().toString()
    }
}
object  QuyTacDon_2319 {
    fun taoMaDon_2319(soThuTu: Int) : String {
        return "D$soThuTu"
    }

    fun phanLoai_2319(soLuong:Int) : String {
        return when (soLuong) {
            in 1..3 -> "Đơn nhỏ"
                in 4..6 -> "Đơn vừa"

        }
    }
}