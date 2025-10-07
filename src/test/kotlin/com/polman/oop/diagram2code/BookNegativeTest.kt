package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class BookNegativeTest {

    @Test
    fun `gagal membuat Book dengan id blank`() {
        val ex = assertThrows<IllegalArgumentException> {
            Book(id = "", title = "X", author = "Y", year = 2000, totalCount = 1)
        }
        assertTrue(ex.message!!.lowercase().contains("id"))
    }

    @Test
    fun `gagal membuat Book dengan year tidak wajar`() {
        val ex = assertThrows<IllegalArgumentException> {
            Book(id = "B002", title = "X", author = "Y", year = 1200, totalCount = 1)
        }
        assertTrue(ex.message!!.lowercase().contains("year"))
    }

    @Test
    fun `gagal membuat Book dengan totalCount negatif`() {
        val ex = assertThrows<IllegalArgumentException> {
            Book("B009", "Invalid Count", "Tester", 2010, totalCount = -1)
        }
        assertTrue(
            ex.message!!.lowercase().contains("totalcount") ||
                    ex.message!!.lowercase().contains("count") ||
                    ex.message!!.lowercase().contains("negatif")
        )
    }

    @Test
    fun `loan tidak menurunkan stok di bawah nol meskipun dipanggil berulang`() {
        val m = Member("M021", "Fira", MemberLevel.GOLD)
        val b = Book("B021", "AI Basics", "OpenAI", 2022, totalCount = 1)

        assertTrue(b.loan(m))
        assertFalse(b.loan(m)) // stok habis
        assertEquals(0, b.available())
        assertFalse(b.inStock())

        // repeated calls still safe
        repeat(3) { assertFalse(b.loan(m)) }
        assertEquals(0, b.available())
    }

    @Test
    fun `returnOne melempar exception jika over-capacity`() {
        val b = Book("B022", "Deep Learning", "Goodfellow", 2016, totalCount = 1)
        assertEquals(1, b.available())

        val ex = assertThrows<IllegalArgumentException> {
            b.returnOne() // sudah penuh dari awal
        }
        assertTrue(
            ex.message!!.lowercase().contains("sudah tersedia") ||
                    ex.message!!.lowercase().contains("penuh") ||
                    ex.message!!.lowercase().contains("over")
        )
    }

    @Test
    fun `info format konsisten setelah operasi`() {
        val m = Member("M011", "Andi", MemberLevel.REGULAR)
        val b = Book("B011", "Patterns", "GoF", 1994, totalCount = 1)
        assertTrue(b.loan(m))
        assertEquals("Book[id=B011, title='Patterns', author='GoF', year=1994, stock=0/1]", b.info())
        b.returnOne()
        assertEquals("Book[id=B011, title='Patterns', author='GoF', year=1994, stock=1/1]", b.info())
    }
}
