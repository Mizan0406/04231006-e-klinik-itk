# 🏥 E-Klinik Kampus ITK — Sistem Pendaftaran Berobat

> **UTS Pemrograman Berorientasi Objek (TE2514027)**  
> Semester Genap 2025/2026 — Institut Teknologi Kalimantan  
> Tema 5: E-Klinik Kampus (Pendaftaran Berobat)

---

## 📋 Deskripsi Proyek

Sistem simulasi pendaftaran berobat digital di klinik kampus ITK, dibangun menggunakan **Kotlin** dengan menerapkan konsep **Enkapsulasi (Data Hiding)** secara penuh.

Sistem menjamin bahwa:
- Kuota harian dokter **tidak bisa dimanipulasi sembarangan** dari luar class
- Pendaftaran pasien **hanya bisa dilakukan** melalui jalur resmi yang memiliki validasi bisnis
- Atribut sensitif (kuota, nomor antrian, status) **terlindungi** oleh modifier `private`

---

## 🏗️ Struktur Proyek

```
e-klinik-itk/
├── src/
│   └── main/
│       └── kotlin/
│           ├── Dokter.kt    ← Enkapsulasi kuotaHarian
│           ├── Antrian.kt   ← Enkapsulasi nomor antrian & daftar pasien
│           ├── Pasien.kt    ← Enkapsulasi status & nomor antrian
│           └── Main.kt      ← Simulasi SUKSES & GAGAL
├── README.md
└── .gitignore
```

---

## 🔐 Konsep Enkapsulasi yang Diterapkan

| Atribut Sensitif | Class | Modifier | Jalur Resmi Perubahan |
|---|---|---|---|
| `_kuotaHarian` | `Dokter` | `private var` | `kurangiKuota()` |
| `_nomorAntrian` | `Antrian` | `private var` | `daftarkanPasien()` |
| `_daftarPasien` | `Antrian` | `private val` | `daftarkanPasien()` |
| `_nomorAntrian` | `Pasien` | `private var` | `daftar()` |
| `_statusTerdaftar` | `Pasien` | `private var` | `daftar()` |

---

## ⚙️ Aturan Bisnis (Business Rules)

1. ✅ Pasien **hanya bisa mendaftar** jika `kuotaHarian` Dokter `> 0`
2. ✅ Setelah mendaftar berhasil, `_nomorAntrian` bertambah **+1** dan `_kuotaHarian` berkurang **-1**
3. ✅ Jika kuota **habis (= 0)**, sistem menolak pendaftaran dan mencetak pesan error
4. ✅ Atribut `private` **tidak dapat diakses/diubah langsung** dari luar class (`Compile Error`)
5. ✅ Pasien yang sudah terdaftar **tidak bisa mendaftar ulang** ke antrian yang sama

---

## 🚀 Cara Menjalankan

### Opsi 1 — Kotlin Playground (paling mudah, tanpa install)
1. Buka https://play.kotlinlang.org
2. Copy semua isi keempat file `.kt` ke satu editor (urutan: `Dokter` → `Antrian` → `Pasien` → `Main`)
3. Klik **Run ▶**

### Opsi 2 — IntelliJ IDEA
1. Buka IntelliJ IDEA → **File → Open** → pilih folder `e-klinik-itk`
2. Buka `src/main/kotlin/Main.kt`
3. Klik tombol **▶ Run** di sebelah `fun main()`

### Opsi 3 — Terminal (dengan kotlinc)
```bash
# Compile semua file Kotlin
kotlinc src/main/kotlin/*.kt -include-runtime -d eklinik.jar

# Jalankan
java -jar eklinik.jar
```

---

## 📟 Contoh Output Simulasi

```
╔══════════════════════════════════════════════════════╗
║      SIMULASI SISTEM E-KLINIK KAMPUS ITK            ║
╚══════════════════════════════════════════════════════╝

Info Awal  ➜  Dr. Budi Santoso (Dokter Umum) | Sisa Kuota Hari Ini: 2

─── SIMULASI SUKSES ─────────────────────────────────────
╔══════════════════════════════════════════════════════╗
║  [SUKSES] PENDAFTARAN BERHASIL                      ║
║  Pasien       : Ahmad Rizki                         ║
║  No. Antrian  : 1  |  Sisa Kuota: 1                ║
╚══════════════════════════════════════════════════════╝

─── SIMULASI GAGAL (Kuota Habis) ────────────────────────
╔══════════════════════════════════════════════════════╗
║  [GAGAL] PENDAFTARAN DITOLAK                        ║
║  Pasien  : Budi Setiawan                            ║
║  Alasan  : Kuota harian Dr. Budi Santoso PENUH (0) ║
╚══════════════════════════════════════════════════════╝

─── STATUS AKHIR ────────────────────────────────────────
  ✓ Ahmad Rizki  →  TERDAFTAR  |  No. Antrian: 1
  ✓ Siti Rahayu  →  TERDAFTAR  |  No. Antrian: 2
  ✗ Budi Setiawan  →  Tidak terdaftar dalam antrian manapun
```

---

## 📊 Class Diagram (Ringkas)

```
┌─────────────────────┐        ┌──────────────────────────┐
│       Pasien        │        │          Antrian         │
├─────────────────────┤  uses  ├──────────────────────────┤
│ + nama: String      │───────▶│ + dokter: Dokter         │
│ + noKTP: String     │        │ - _nomorAntrian: Int     │
│ - _nomorAntrian: Int│        │ - _daftarPasien: MList   │
│ - _statusTerdaftar  │        ├──────────────────────────┤
├─────────────────────┤        │ + daftarkanPasien(): Int │
│ + daftar()          │        │ + tampilkanDaftar()      │
│ + lihatStatus()     │        └────────────┬─────────────┘
└─────────────────────┘             has-a ◇│
                                           ▼
                              ┌──────────────────────────┐
                              │          Dokter          │
                              ├──────────────────────────┤
                              │ + nama: String           │
                              │ + spesialisasi: String   │
                              │ - _kuotaHarian: Int      │
                              ├──────────────────────────┤
                              │ + kurangiKuota(): Boolean│
                              │ + infoKuota(): Unit      │
                              └──────────────────────────┘
```

---

## 👤 Informasi Mahasiswa

| | |
|---|---|
| **Nama** | [Nama Lengkap Anda] |
| **NIM** | [NIM Anda] |
| **Kelas / Asisten** | [Nama Asisten Kelas] |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (TE2514027) |
| **Institusi** | Institut Teknologi Kalimantan |

---

*~ Junjung Tinggi Integritas Kode Anda ~*
