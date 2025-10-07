package com.polman.oop.diagram2code

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class MemberLibrarianNegativeTest {

    @Test
    fun `member calculateFee non-positif days menghasilkan 0`() {
        val m = Member("M200", "Gilang", MemberLevel.REGULAR)
        assertEquals(0.0, m.calculateFee(0), 0.000001)
        assertEquals(0.0, m.calculateFee(-5), 0.000001)
    }

    @Test
    fun `librarian staffCode nonblank`() {
        val ex = assertThrows<IllegalArgumentException> {
            Librarian("L100", "Sari", "")
        }
        // pesan bisa bervariasi kapitalisasi -> periksa lowercase
        assertTrue(ex.message!!.lowercase().contains("staffcode") || ex.message!!.lowercase().contains("staff"))
    }

    @Test
    fun `librarian tidak dikenai denda`() {
        val l = Librarian("L101", "Rina", "SC-01")
        assertEquals(0.0, l.calculateFee(10), 0.000001)
        assertEquals(0.0, l.calculateFee(-3), 0.000001)
    }
}
