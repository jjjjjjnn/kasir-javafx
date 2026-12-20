# Aplikasi Kasir (Java + JavaFX)

Tugas kelompok Studi Kasus 4: Sistem Kasir dan Pemesanan Makanan.

## Struktur
```
src/main/java/kasir/
├── MainApp.java                 (Anggota 3)
├── model/                       (Anggota 3)
└── controller/KasirController   (Anggota 2)
src/main/resources/kasir/view/
├── kasir.fxml                   (Anggota 1)
└── kasir.css                    (Anggota 1)
```

## Menjalankan
```
mvn javafx:run
```
Atau buka folder ini di IntelliJ / VS Code sebagai proyek Maven, lalu jalankan `MainApp`.
Butuh JDK 17+.

## Daftar fx:id (acuan Anggota 2)
| fx:id | Tipe | Fungsi |
|---|---|---|
| txtNama | TextField | Nama pelanggan |
| cbNasiGoreng / cbMieGoreng / cbBakso / cbEsTeh | CheckBox | Pilihan menu |
| txtJumlahNasiGoreng / txtJumlahMieGoreng / txtJumlahBakso / txtJumlahEsTeh | TextField | Jumlah tiap menu |
| btnHitung / btnReset / btnKeluar | Button | Tombol aksi |
| lblPesan | Label | Pesan validasi / error |
| lblRingkasan | Label | Ringkasan menu terpilih |
| lblTotal | Label | Total pembayaran |

Handler: `handleHitung`, `handleReset`, `handleKeluar` (onAction di FXML).

## Alur Git
`git pull` -> buat branch (`fitur-view`, `fitur-controller`, `fitur-model`) -> commit kecil -> push -> Pull Request ke `main`.
