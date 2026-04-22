/**
 * ================================================================
 *   E-KLINIK KAMPUS ITK — Sistem Pendaftaran Berobat
 *   Tema 5 — UTS Pemrograman Berorientasi Objek TE2514027
 *   Semester Genap 2025/2026
 * ================================================================
 *
 *  Cara menjalankan:
 *    - IntelliJ IDEA : Klik tombol ▶ di sebelah fun main()
 *    - Kotlin Playground : https://play.kotlinlang.org
 *      (copy-paste seluruh isi ke satu file, hapus keyword 'class'
 *       yang terpisah lalu jalankan)
 *    - Terminal (jika kotlinc tersedia):
 *        kotlinc src/main/kotlin/*.kt -include-runtime -d eklinik.jar
 *        java -jar eklinik.jar
 *
 *  Struktur file:
 *    Dokter.kt  — class Dokter   (enkapsulasi kuotaHarian)
 *    Antrian.kt — class Antrian  (enkapsulasi nomor antrian & daftar pasien)
 *    Pasien.kt  — class Pasien   (enkapsulasi status & nomor antrian)
 *    Main.kt    — fun main()     (simulasi GAGAL & SUKSES)
 * ================================================================
 */

fun main() {

    println()
    println("╔══════════════════════════════════════════════════════╗")
    println("║      SIMULASI SISTEM E-KLINIK KAMPUS ITK            ║")
    println("║      Pemrograman Berorientasi Objek — UTS 2026      ║")
    println("╚══════════════════════════════════════════════════════╝")
    println()

    // ================================================================
    // INISIALISASI OBJEK
    // Dokter hanya punya kuota 2 untuk hari ini → pasien ke-3 akan ditolak
    // ================================================================
    val dokterUmum = Dokter(
        nama         = "Budi Santoso",
        spesialisasi = "Dokter Umum",
        kuotaHarian  = 2
    )
    val antrian = Antrian(dokterUmum)

    val pasien1 = Pasien(nama = "Ahmad Rizki",   noKTP = "3201010101010001")
    val pasien2 = Pasien(nama = "Siti Rahayu",   noKTP = "3201010101010002")
    val pasien3 = Pasien(nama = "Budi Setiawan", noKTP = "3201010101010003")

    // Tampilkan info awal dokter
    print("Info Awal  ➜  ")
    dokterUmum.infoKuota()
    println()


    // ================================================================
    // SIMULASI SUKSES
    // Pasien 1 & 2 mendaftar saat kuota masih tersedia
    // ================================================================
    println("─────────────────────────────────────────────────────────")
    println("  SIMULASI SUKSES — Kuota masih tersedia (kuota = 2)")
    println("─────────────────────────────────────────────────────────")
    println()

    pasien1.daftar(antrian)
    println()
    pasien2.daftar(antrian)
    println()


    // ================================================================
    // SIMULASI GAGAL
    // Pasien 3 mencoba mendaftar saat kuota sudah habis (= 0)
    // Sistem WAJIB menolak → membuktikan enkapsulasi berjalan
    // ================================================================
    println("─────────────────────────────────────────────────────────")
    println("  SIMULASI GAGAL — Kuota sudah habis (kuota = 0)")
    println("─────────────────────────────────────────────────────────")
    println()

    pasien3.daftar(antrian)
    println()


    // ================================================================
    // SIMULASI GAGAL TAMBAHAN — PERCOBAAN AKSES LANGSUNG (DIBLOKIR)
    // Baris di bawah ini sengaja di-comment karena akan menyebabkan
    // COMPILE ERROR — membuktikan enkapsulasi benar-benar bekerja.
    // ================================================================
    println("─────────────────────────────────────────────────────────")
    println("  SIMULASI GAGAL — Percobaan akses/ubah atribut private")
    println("─────────────────────────────────────────────────────────")
    println()
    println("  Kode berikut (di-comment) akan menyebabkan COMPILE ERROR:")
    println("    // dokterUmum._kuotaHarian = 99   ← ERROR: Cannot access '_kuotaHarian'")
    println("    // antrian._nomorAntrian   = 0    ← ERROR: Cannot access '_nomorAntrian'")
    println("    // pasien1._statusTerdaftar = false ← ERROR: Cannot access '_statusTerdaftar'")
    println()
    println("  ✅ Sistem AMAN: tidak ada jalur akses langsung ke atribut sensitif.")
    println()


    // ================================================================
    // SIMULASI GAGAL — DAFTAR ULANG (Pasien sudah terdaftar)
    // ================================================================
    println("─────────────────────────────────────────────────────────")
    println("  SIMULASI GAGAL — Pasien mencoba mendaftar ulang")
    println("─────────────────────────────────────────────────────────")
    println()

    pasien1.daftar(antrian)   // Sudah terdaftar → sistem menolak pendaftaran ulang
    println()


    // ================================================================
    // REKAPITULASI STATUS AKHIR
    // ================================================================
    println("─────────────────────────────────────────────────────────")
    println("  STATUS AKHIR SEMUA PASIEN")
    println("─────────────────────────────────────────────────────────")
    println()
    pasien1.lihatStatus()
    pasien2.lihatStatus()
    pasien3.lihatStatus()
    println()

    print("Info Akhir ➜  ")
    dokterUmum.infoKuota()
    println()

    antrian.tampilkanDaftarAntrian()

    println()
    println("╔══════════════════════════════════════════════════════╗")
    println("║  Simulasi selesai. Semua aturan bisnis terpenuhi.   ║")
    println("╚══════════════════════════════════════════════════════╝")
    println()
}
