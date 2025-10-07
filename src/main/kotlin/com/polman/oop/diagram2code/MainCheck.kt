package com.polman.oop.diagram2code

fun main() {
    println("=== TEMPLATE OOP: Lengkapi TODO di kelas-kelas terlebih dahulu ===")

    val m1 = Member("M001", "Ani", MemberLevel.REGULAR)
    val m2 = Member("M002", "Budi", MemberLevel.PLATINUM)
    val lib1 = Librarian("L001", "Sari", "LIB-777")
    println(m1.showInfo())
    println(m2.showInfo())
    println(lib1.showInfo())
    println()

    m1.name = "  Ani Putri  "
    println("Nama m1: '${m1.name}'")
    println()

    println("Fee REGULAR (3 hari): ${m1.calculateFee(3)}")
    println("Fee PLATINUM (3 hari): ${m2.calculateFee(3)}")
    println("Fee Librarian (3 hari): ${lib1.calculateFee(3)}")
    println()

    val b1 = Book("B001", "Clean Code", "Robert C. Martin", 2008, 2)
    println(b1.info())

    var loanSuccess: Boolean

    loanSuccess = b1.loan(m1)
    println("Peminjaman 1 (sukses=$loanSuccess) -> stok=${b1.available()}") // stok=1

    loanSuccess = b1.loan(m2)
    println("Peminjaman 2 (sukses=$loanSuccess) -> stok=${b1.available()}") // stok=0

    loanSuccess = b1.loan(m1)
    println("Peminjaman 3 (stok habis, sukses=$loanSuccess) -> stok=${b1.available()}") // stok=0
    println()

    b1.returnOne()
    println("Setelah returnOne ke-1 -> stok=${b1.available()}") // stok=1

    b1.returnOne()
    println("Setelah returnOne ke-2 -> stok=${b1.available()}") // stok=2

    try {
        println("Mencoba returnOne ke-3 (seharusnya gagal)...")
        b1.returnOne()
    } catch (e: IllegalArgumentException) {
        println("SUKSES: Exception over-capacity tertangkap -> ${e.message}")
    }
}