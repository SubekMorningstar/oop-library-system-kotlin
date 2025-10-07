package com.polman.oop.diagram2code

abstract class Person(id: String, name: String) {
    val id: String = id

    var name: String = ""
        set(value) {
            validateName(value)
            field = value.trim()
        }

    init {
        require(this.id.isNotBlank()) { "id tidak boleh kosong" }
        this.name = name
    }

    protected fun validateName(name: String) {
        require(name.trim().length in 2..100) { "nama harus 2..100 karakter" }
    }

    abstract fun showInfo(): String
    abstract fun calculateFee(daysLate: Int): Double
}
