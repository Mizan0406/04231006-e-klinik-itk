/**
 * CLASS: Dokter
 * =============================================================
 * Merepresentasikan entitas Dokter dalam Sistem E-Klinik ITK.
 *
 * ENKAPSULASI:
 *   - _kuotaHarian bersifat private → tidak bisa diubah langsung
 *     dari luar class dengan operator =
 *   - Perubahan kuota HANYA boleh terjadi via method kurangiKuota()
 *     yang mengandung validasi bisnis ketat.
 *
 * Aturan Bisnis:
 *   - Kuota harian tidak boleh menjadi negatif (minimum = 0)
 *   - Kuota hanya bisa berkurang, bukan ditambah sembarangan
 * =============================================================
 */
class Dokter(
    val nama: String,
    val spesialisasi: String,
    kuotaHarian: Int
) {

    // ----------------------------------------------------------------
    // ATRIBUT PRIVATE (Data Hiding)
    // ----------------------------------------------------------------
    // Tidak dapat diakses atau diubah langsung dari luar class.
    // Contoh yang DILARANG dari luar: dokter._kuotaHarian = 99  ← ERROR
    private var _kuotaHarian: Int = kuotaHarian

    // ----------------------------------------------------------------
    // PROPERTY PUBLIC (Read-Only Getter)
    // ----------------------------------------------------------------
    // Pihak luar hanya boleh MEMBACA nilai kuota, tidak mengubahnya.
    val kuotaHarian: Int
        get() = _kuotaHarian

    // ----------------------------------------------------------------
    // METHOD RESMI — Satu-satunya jalur untuk mengurangi kuota
    // ----------------------------------------------------------------
    /**
     * Mengurangi kuota harian dokter sebesar 1.
     * Validasi: Kuota tidak akan dikurangi jika sudah 0.
     *
     * @return true  jika kuota berhasil dikurangi
     * @return false jika kuota sudah habis (= 0)
     */
    fun kurangiKuota(): Boolean {
        return if (_kuotaHarian > 0) {
            _kuotaHarian--
            true
        } else {
            false
        }
    }

    /**
     * Menampilkan informasi dokter beserta sisa kuota harian.
     */
    fun infoKuota() {
        println("Dr. $nama ($spesialisasi) | Sisa Kuota Hari Ini: $_kuotaHarian")
    }
}
