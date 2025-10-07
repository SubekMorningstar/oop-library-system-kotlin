package com.polman.oop.diagram2code

class Librarian(
    id: String,
    name: String,
    val staffCode: String
) : Person(id, name) {

    init {
        // TODO: validasi staffCode non-blank
        require(staffCode.isNotBlank()) { "StaffCode tidak boleh kosong" }
    }

    override fun showInfo(): String {
        // TODO: kembalikan string informatif, mis: "Librarian[id=..., name=..., staffCode=...]"
        return "Librarian[id=$id, name=$name, staffCode=$staffCode]"
    }

    override fun calculateFee(daysLate: Int): Double {
        // TODO: Pustakawan tidak kena denda, kembalikan 0.0
        return 0.0
    }
}