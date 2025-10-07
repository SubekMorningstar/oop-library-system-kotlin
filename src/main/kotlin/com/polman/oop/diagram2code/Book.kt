package com.polman.oop.diagram2code

class Book(
    val id: String,
    val title: String,
    val author: String,
    val year: Int,
    val totalCount: Int
) : Loanable {

    private var availableCount: Int

    init {
        // ✅ VALIDASI SESUAI TEST
        // - id tidak boleh blank → pesan harus mengandung "id"
        // - title dan author tidak boleh blank
        // - year harus dalam rentang 1400..2100 → pesan harus mengandung "year"
        // - totalCount >= 0
        require(id.isNotBlank()) { "id tidak boleh kosong" }
        require(title.isNotBlank()) { "title tidak boleh kosong" }
        require(author.isNotBlank()) { "author tidak boleh kosong" }
        require(year in 1400..2100) { "year tidak wajar" }
        require(totalCount >= 0) { "totalCount tidak boleh negatif" }

        // set availableCount = totalCount
        this.availableCount = totalCount
    }

    fun inStock(): Boolean {
        // ✅ true jika masih ada stok
        return availableCount > 0
    }

    override fun loan(to: Member): Boolean {
        // ✅ Jika stok tersedia, kurangi 1 dan return true
        // Jika tidak, return false (tidak exception)
        if (inStock()) {
            availableCount--
            return true
        }
        return false
    }

    fun returnOne() {
        // ✅ Tambahkan stok kembali
        // Jika sudah penuh, lempar exception
        if (availableCount == totalCount) {
            throw IllegalArgumentException("Tidak bisa return: semua eksemplar sudah tersedia")
        }
        availableCount++
    }

    fun available(): Int {
        // ✅ Mengembalikan jumlah stok yang tersedia
        return availableCount
    }

    fun info(): String {
        // ✅ Ringkasan informasi buku
        return "Book[id=$id, title='$title', author='$author', year=$year, stock=$availableCount/$totalCount]"
    }
}
