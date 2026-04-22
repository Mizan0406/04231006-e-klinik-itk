/**
 * CLASS: Pasien
 * =============================================================
 * Merepresentasikan entitas Pasien dalam Sistem E-Klinik ITK.
 *
 * ENKAPSULASI:
 *   - _nomorAntrian    : private → hanya berubah jika daftar sukses
 *   - _statusTerdaftar : private → tidak bisa diset true dari luar
 *     tanpa melalui proses pendaftaran yang sah
 *
 * Aturan Bisnis:
 *   - Status terdaftar hanya menjadi true setelah pendaftaran
 *     ke Antrian berhasil (nomor antrian valid > 0)
 *   - Pasien tidak bisa mendaftarkan dirinya sendiri ke dua
 *     antrian berbeda (satu pasien satu antrian per session)
 * =============================================================
 */
class Pasien(
    val nama: String,
    val noKTP: String
) {

    // ----------------------------------------------------------------
    // ATRIBUT PRIVATE (Data Hiding)
    // ----------------------------------------------------------------
    // Contoh yang DILARANG: pasien._statusTerdaftar = true  ← ERROR
    // Contoh yang DILARANG: pasien._nomorAntrian = 99       ← ERROR
    private var _nomorAntrian: Int = 0
    private var _statusTerdaftar: Boolean = false

    // ----------------------------------------------------------------
    // PROPERTY PUBLIC (Read-Only Getter)
    // ----------------------------------------------------------------
    val nomorAntrian: Int
        get() = _nomorAntrian

    val statusTerdaftar: Boolean
        get() = _statusTerdaftar

    // ----------------------------------------------------------------
    // METHOD RESMI — Jalur Resmi untuk Mendaftar ke Antrian
    // ----------------------------------------------------------------
    /**
     * Mendaftarkan pasien ini ke dalam sebuah antrian dokter.
     * Proses validasi sepenuhnya didelegasikan ke Antrian.daftarkanPasien().
     *
     * State pasien HANYA diperbarui jika pendaftaran benar-benar sukses.
     *
     * @param antrian Objek Antrian yang dituju
     */
    fun daftar(antrian: Antrian) {
        // Cegah pasien yang sudah terdaftar mendaftar ulang
        if (_statusTerdaftar) {
            println("[INFO] $nama sudah terdaftar dengan No. Antrian: $_nomorAntrian. " +
                    "Tidak perlu mendaftar ulang.")
            return
        }

        // Delegasikan proses & validasi ke Antrian
        val nomor = antrian.daftarkanPasien(nama)

        // Update state HANYA jika sukses (nomor > 0)
        if (nomor > 0) {
            _nomorAntrian = nomor
            _statusTerdaftar = true
        }
    }

    /**
     * Menampilkan status pendaftaran pasien saat ini.
     */
    fun lihatStatus() {
        if (_statusTerdaftar) {
            println("  ✓ $nama  →  TERDAFTAR  |  No. Antrian: $_nomorAntrian")
        } else {
            println("  ✗ $nama  →  Tidak terdaftar dalam antrian manapun")
        }
    }
}
