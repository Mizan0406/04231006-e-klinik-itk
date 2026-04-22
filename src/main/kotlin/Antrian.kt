/**
 * CLASS: Antrian
 * =============================================================
 * Merepresentasikan entitas Antrian dalam Sistem E-Klinik ITK.
 * Antrian berkaitan erat dengan satu Dokter (Aggregation).
 *
 * ENKAPSULASI:
 *   - _nomorAntrian  : private → tidak bisa di-reset dari luar
 *   - _daftarPasien  : private MutableList → tidak bisa dimanipulasi
 *     langsung; getter mengembalikan salinan read-only (List<String>)
 *
 * Aturan Bisnis:
 *   - Pendaftaran HANYA diterima jika kuotaHarian Dokter > 0
 *   - Jika kuota habis → sistem menolak & mengembalikan -1
 *   - Nomor antrian bersifat auto-increment (tidak bisa di-set manual)
 * =============================================================
 */
class Antrian(val dokter: Dokter) {

    // ----------------------------------------------------------------
    // ATRIBUT PRIVATE (Data Hiding)
    // ----------------------------------------------------------------
    private var _nomorAntrian: Int = 0
    private val _daftarPasien: MutableList<String> = mutableListOf()

    // ----------------------------------------------------------------
    // PROPERTY PUBLIC (Read-Only Getter)
    // ----------------------------------------------------------------
    val nomorAntrian: Int
        get() = _nomorAntrian

    // Mengembalikan SALINAN list agar list internal tidak bisa
    // dimanipulasi dari luar (misal: antrian.daftarPasien.clear() ← aman)
    val daftarPasien: List<String>
        get() = _daftarPasien.toList()

    // ----------------------------------------------------------------
    // METHOD RESMI — Custom Setter dengan Validasi Bisnis
    // ----------------------------------------------------------------
    /**
     * Mendaftarkan pasien ke dalam antrian dokter.
     *
     * VALIDASI BISNIS (If-Else):
     *   1. Cek apakah kuotaHarian Dokter masih > 0
     *      → Jika TIDAK: tampilkan pesan error, kembalikan -1
     *      → Jika YA   : proses pendaftaran, update state, kembalikan nomor antrian
     *
     * @param namaPasien Nama pasien yang akan didaftarkan
     * @return Nomor antrian (Int > 0) jika sukses, atau -1 jika gagal
     */
    fun daftarkanPasien(namaPasien: String): Int {
        // VALIDASI: Tolak jika kuota dokter sudah habis
        if (dokter.kuotaHarian <= 0) {
            println("╔══════════════════════════════════════════════════╗")
            println("║  [GAGAL] PENDAFTARAN DITOLAK                     ║")
            println("╠══════════════════════════════════════════════════╣")
            println("║  Pasien     : $namaPasien")
            println("║  Alasan     : Kuota harian Dr. ${dokter.nama}")
            println("║               sudah PENUH (0 sisa).")
            println("║  Solusi     : Daftar di hari berikutnya.         ║")
            println("╚══════════════════════════════════════════════════╝")
            return -1
        }

        // PROSES: Kurangi kuota & tambahkan ke daftar antrian
        dokter.kurangiKuota()
        _nomorAntrian++
        _daftarPasien.add(namaPasien)

        println("╔══════════════════════════════════════════════════╗")
        println("║  [SUKSES] PENDAFTARAN BERHASIL                   ║")
        println("╠══════════════════════════════════════════════════╣")
        println("║  Pasien       : $namaPasien")
        println("║  Dokter       : Dr. ${dokter.nama}")
        println("║  No. Antrian  : $_nomorAntrian")
        println("║  Sisa Kuota   : ${dokter.kuotaHarian}")
        println("╚══════════════════════════════════════════════════╝")

        return _nomorAntrian
    }

    /**
     * Menampilkan seluruh daftar pasien yang sudah terdaftar
     * dalam antrian dokter ini.
     */
    fun tampilkanDaftarAntrian() {
        println("\n========== DAFTAR ANTRIAN Dr. ${dokter.nama} ==========")
        if (_daftarPasien.isEmpty()) {
            println("  (Belum ada pasien terdaftar)")
        } else {
            _daftarPasien.forEachIndexed { index, nama ->
                println("  ${index + 1}. $nama")
            }
        }
        println("=".repeat(50))
    }
}
