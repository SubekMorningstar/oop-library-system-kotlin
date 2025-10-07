package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class PersonNegativeTest {

    @Test
    fun `gagal membuat Member jika name blank`() {
        val ex = assertThrows<IllegalArgumentException> {
            Member("M100", " ", MemberLevel.REGULAR)
        }
        assertTrue(ex.message!!.lowercase().contains("nama"))
    }

    @Test
    fun `setter name melakukan trim dan menolak nama terlalu pendek`() {
        val m = Member("M003", "   Budi Santoso   ", MemberLevel.PLATINUM)
        assertEquals("Budi Santoso", m.name)

        val ex = assertThrows<IllegalArgumentException> {
            m.name = "A" // < 2 huruf
        }
        assertTrue(ex.message!!.lowercase().contains("nama"))
    }

    @Test
    fun `gagal membuat Person turunannya jika id blank`() {
        val ex = assertThrows<IllegalArgumentException> {
            Member("", "Rani", MemberLevel.GOLD)
        }
        assertTrue(ex.message!!.lowercase().contains("id"))
    }
}
