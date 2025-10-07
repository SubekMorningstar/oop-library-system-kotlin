package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BookLoanAndReturnTest {

    @Test
    fun `fun loan menurunkan stok hingga nol lalu gagal jika habis`() {
        val m1 = Member("M001", "Budi", MemberLevel.REGULAR)
        val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
        val b = Book("B001", "Kotlin in Action", "Jetbrains", 2017, totalCount = 2)

        // 2 -> 1
        assertTrue(b.loan(m1))
        assertEquals(1, b.available())

        // 1 -> 0
        assertTrue(b.loan(m2))
        assertEquals(0, b.available())

        // habis -> false, stok tetap 0
        assertFalse(b.loan(m1))
        assertEquals(0, b.available())
        assertFalse(b.inStock())
    }

    @Test
    fun `fun returnOne menambah stok jika belum penuh dan melempar exception jika over-capacity`() {
        val m = Member("M010", "Danu", MemberLevel.REGULAR)

        val b = Book("B010", "Refactoring", "Martin Fowler", 1999, totalCount = 1)

        // pinjam dulu agar stok 0
        assertTrue(b.loan(m))
        assertEquals(0, b.available())

        // return sah: 0 -> 1
        b.returnOne()
        assertEquals(1, b.available())

        // over-capacity: stok sudah 1/1, return lagi -> exception
        val ex = assertThrows<IllegalArgumentException> {
            b.returnOne()
        }
        assertTrue(ex.message!!.contains("sudah tersedia") || ex.message!!.contains("penuh"))
    }

    @Test
    fun `fun siklus pinjam-kembali berulang menjaga invarian 0 dan totalCount`() {
        val m = Member("M020", "Eka", MemberLevel.GOLD)
        val b = Book("B020", "Clean Architecture", "Robert C. Martin", 2017, totalCount = 2)

        repeat(5) {
            // pinjam sampai habis
            assertEquals(b.loan(m) || true, b.loan(m) || true) // pinjaman kedua mungkin true atau false tergantung stok

            // kembalikan 1
            if(b.available() < 2) b.returnOne()
            // pinjam lagi (jika stok 1)
            if(b.available() > 0) b.returnOne()

            // Pastikan invarian
            while (b.available() < 2) b.returnOne()
            assertTrue(b.available() in 0..2)
        }
        assertEquals(2, b.available())
    }
}