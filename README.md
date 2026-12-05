# Pemesanan Homestay (Java Swing + MySQL)

Aplikasi desktop CRUD untuk sistem pemesanan homestay. Dibuat dengan NetBeans (Java Swing) dan MySQL, mengikuti struktur proyek contoh dosen (`praktekpbo`).

- **Nama proyek:** pemesanan_homestay_2410010643
- **Database:** pemesanan_homestay_2410010643
- **Main class:** `pemesanan_homestay_2410010643.Pemesanan_homestay_2410010643`

## Kebutuhan

- NetBeans IDE (JDK 17 atau lebih baru)
- XAMPP / MySQL (port 3306, user `root`, tanpa password)
- MySQL Connector/J (sudah disertakan di folder `lib/`)

## Cara menjalankan

1. Nyalakan **Apache** dan **MySQL** di XAMPP.
2. Buka phpMyAdmin, buat database `pemesanan_homestay_2410010643`, lalu **Import** file `database/pemesanan_homestay_2410010643.sql`.
3. Buka folder proyek di NetBeans (**File > Open Project**).
4. Klik kanan proyek > **Properties > Libraries**, pilih **Java Platform** sesuai JDK yang terpasang.
5. Klik **Run**. Halaman utama akan tampil.

## Struktur proyek

```
src/
  crud/crud.java                   koneksi database + method simpan/ubah/hapus tiap tabel
  frame/frameUtama.java            halaman utama (tombol ke semua form)
  frame/frame<Tabel>.java          satu form CRUD per tabel
  pemesanan_homestay_2410010643/   kelas main
lib/mysql-connector-j-26.10.0.jar  driver MySQL
database/*.sql                     dump database
```

## Form yang tersedia

| Form | Tabel |
|------|-------|
| frameUsers | users |
| frameAdmin | admin |
| frameKategori | kategori_homestay |
| frameHomestay | homestay |
| frameKamar | kamar |
| frameFasilitas | fasilitas |
| frameFaq | faq |
| framePemesanan | pemesanan |
| framePembayaran | pembayaran |

## Cara memakai form

- **Simpan:** isi semua kolom (ID diketik manual), lalu klik *Simpan*. Jika ID sudah ada, muncul pesan "Data duplikasi" dan datanya ditampilkan.
- **Ubah:** pilih baris di tabel (atau ketik ID), ubah isinya, lalu klik *Ubah*.
- **Hapus:** pilih baris di tabel, lalu klik *Hapus*.
- Mengetik ID di kolom pertama otomatis memuat data yang cocok.
- Kolom `created_at` terisi otomatis oleh database.
- Kolom boleh kosong (deskripsi, foto, email, dll.) disimpan sebagai NULL.
- Format tanggal: `yyyy-MM-dd` (contoh `2026-12-10`); tanggal pembayaran: `yyyy-MM-dd HH:mm:ss`.
- Kolom enum diisi dengan nilai yang valid:
  - homestay.status: `tersedia`, `tidak tersedia`
  - kamar.status: `tersedia`, `penuh`, `perbaikan`
  - users.role: `admin`, `pengurus`, `tamu`
  - pemesanan.status: `menunggu`, `dikonfirmasi`, `selesai`, `dibatalkan`
  - pembayaran.status: `belum_bayar`, `menunggu`, `lunas`, `gagal`

## Catatan penghapusan data (foreign key)

Data induk yang masih dipakai tabel lain tidak bisa dihapus. Hapus data anaknya dulu.

- `users` dipakai oleh `admin`, `homestay` (pengurus), dan `pemesanan`.
- `kamar` dipakai oleh `pemesanan`.
- `kategori_homestay` dipakai oleh `homestay`.
- Hapus `homestay` otomatis menghapus kamar, fasilitas, dan FAQ-nya.
- Hapus `pemesanan` otomatis menghapus pembayarannya.

## Pengaturan koneksi

Ubah di `src/crud/crud.java` jika perlu:

```java
private String username ="root";
private String password ="";
private String urlDatabase ="jdbc:mysql://localhost:3306/pemesanan_homestay_2410010643";
```

## Akun contoh (dari data awal)

| Username | Password | Role |
|----------|----------|------|
| sarulah | admin123 | admin |
| budi | pengurus123 | pengurus |
| ahmad | tamu123 | tamu |

## Pembuat

Sarulah (NPM 2410010643), Universitas Islam Kalimantan MAB Banjarmasin.
