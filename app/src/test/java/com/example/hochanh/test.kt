package com.example.hochanh

import org.junit.Test

class MyTest {

    // --- Bài 1: BMI ---
    fun tinhBMI(cannang: Double, chieucao: Double): Double {
        return cannang / (chieucao * chieucao)
    }

    fun phanLoaiBMI(bmi: Double): String {
        return when {
            bmi < 18.5 -> "Gầy"
            bmi < 24.9 -> "Bình thường"
            bmi < 29.9 -> "Thừa cân"
            else -> "Béo phì"
        }
    }

    // --- Bài 2: Năm nhuận ---
    fun isLeapYear(year: Int): Boolean {
        // Chia hết cho 400 HOẶC (chia hết cho 4 và không chia hết cho 100)
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)
    }

    // --- Bài 3: Tiền điện (Đã sửa logic) ---
    fun tinhTienDien(sochu: Int, gia: Int = 2000): Double {
        return if (sochu <= 100) {
            (sochu * gia).toDouble()
        } else {
            val tienDinhMuc = 100 * gia
            val tienVuotDinhMuc = (sochu - 100) * gia * 1.5
            tienDinhMuc + tienVuotDinhMuc
        }
    }

    @Test
    fun testAllExercises() {
        // Test Bài 1
        val bmi = tinhBMI(70.0, 1.75)
        println("1. BMI: $bmi - Xếp loại: ${phanLoaiBMI(bmi)}")

        // Test Bài 2
        val year = 2024
        println("2. Năm $year có phải năm nhuận không? ${isLeapYear(year)}")

        // Test Bài 3
        val soDien = 150
        val tien = tinhTienDien(soDien)
        // Giải thích: 100 số đầu (100*2000=200k) + 50 số sau (50*2000*1.5=150k) = 350k
        println("3. Với $soDien số điện, số tiền phải trả là: $tien VNĐ")
    }
}
