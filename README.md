# KampusCare — Aplikasi Catatan Fasilitas Kampus

**UTS Pemrograman Mobile 2026/1 — UIN Antasari Banjarmasin**  
Pengembang: **Muhammad Alfin Fathani** | NIM: **240104040150** | Kelas **TI24A**  
Dosen: Muhayat, M.IT.

## Fungsi
Aplikasi Android offline untuk mencatat masalah fasilitas kampus: **Tambah, Lihat, Ubah, Hapus** catatan. Data disimpan menggunakan **Room (SQLite lokal)**, pilihan urutan melalui **SharedPreferences**. Alur UI terdiri dari **MainActivity dengan Fragment Beranda, Daftar, Rincian, Pengaturan** dan **FormActivity untuk tambah/ubah melalui explicit Intent**.

## Alat & konfigurasi
Android Studio (versi terpasang pada komputer penguji, isi saat laporan), Gradle **8.9**, Android Gradle Plugin **8.7.3**, Kotlin **2.0.21**, Java/JDK **17**, **compileSdk 35**, **minSdk 24**, Room **2.6.1**. Memerlukan Android SDK Platform 35, internet sekali untuk sinkronisasi Gradle/dependency, lalu fitur aplikasi berjalan tanpa internet.

## Cara menjalankan
1. Ekstrak ZIP; di Android Studio pilih **Open** lalu folder `KampusCare_UTS` (folder yang berisi `settings.gradle.kts`).
2. Sinkronkan Gradle. Jika Android Studio meminta Gradle SDK pilih Java 17 (bundled JDK yang mendukung Gradle 8.9 bisa juga).
3. Jalankan pada emulator atau perangkat Android 7.0+ (API 24+).
4. Masuk Pengaturan dan periksa identitas. **Isi NIM asli** di `fragment_settings.xml` sebelum finalisasi.
5. Tambahkan minimal 5 catatan dari formulir dengan ≥3 kategori, lalu uji pengubahan, penghapusan, urutan, rotasi, dan force-stop tanpa Clear Storage.

**Catatan Gradle Wrapper:** Karena paket Gradle resmi tidak dapat diunduh di lingkungan pembuatan ZIP, berkas `gradle-wrapper.jar` yang disertakan adalah **bootstrap lokal alternatif**, bukan JAR wrapper resmi Gradle. Ia mengambil distribusi Gradle resmi 8.9 saat pertama dijalankan (perlu internet). Sesudah sinkronisasi di komputer sendiri, **ganti dengan wrapper resmi** memakai perintah `gradle wrapper --gradle-version 8.9` dari instalasi Gradle lokal atau task `wrapper` bila tersedia, lalu commit JAR wrapper resmi. Build belum dapat diverifikasi pada mesin pembuat ZIP; verifikasi lewat Android Studio sebelum pengumpulan.

## Struktur dan arsitektur
- `data/Catatan.kt` — Entity Room, 6 atribut.
- `data/CatatanDao.kt` — query, insert, update, delete, count, sort menurut waktu pembuatan + ID.
- `data/AppDatabase.kt` — database SQLite berbasis file `kampuscare.db`.
- `data/CatatanRepository.kt` — validasi, penyimpanan, dan SharedPreferences.
- `ui/CatatanViewModel.kt` — Flow dan state Memuat/Kosong/Gagal/Berhasil, operasi coroutine.
- `ui/MainActivity.kt`, `ui/home/`, `ui/list/`, `ui/detail/`, `ui/settings/`, `ui/form/` — layar.
- `app/src/main/res/layout/` — XML Views + ViewBinding.
- `dokumentasi/skema_room.sql` — skema SQL logis; `app/schemas` akan berisi JSON export dari Room sesudah build.

## Aturan validasi
Judul 5–100 karakter; kategori: Penerangan/Kebersihan/Perabot/Jaringan/Lainnya; lokasi 3–80; deskripsi 20–500. Pemotongan spasi tepi berlaku sebelum validasi. `id` otomatis tidak berubah saat edit; `waktuDibuat` tidak berubah saat edit. Hapus memerlukan konfirmasi, batal tidak menghapus. Form invalid tidak menyimpan dan menjaga nilai isian.

## Pengujian dan batasan
Lihat `dokumentasi/matriks_uji.md` untuk U01–U15 (**belum diuji sampai diverifikasi nyata**). `dokumentasi/rencana_screenshot_tanpa_duplikasi.md` memetakan bukti tanpa screenshot berulang. Sketsa lima layar + keputusan desain tersedia di `dokumentasi/sketsa_5_layar.md`.

Batasan: catatan hanya tersedia di perangkat terpasang (tidak tersinkron ke cloud); tidak ada lampiran foto, login, atau ekspor data. Menghapus data aplikasi akan menghapus database dan preferensi. Pengaturan nama/NIM masih statis di XML. Perbaikan UI/UX yang diklaim dalam laporan harus berdasarkan temuan uji aktual.

## Demonstrasi dan pertanyaan analitis
1. **Mengapa urutan SharedPreferences, catatan Room?** Urutan adalah satu preferensi kecil berbentuk key-value; catatan merupakan banyak record terstruktur yang butuh query, CRUD, dan ID.
2. **Hubungan SQLite, Entity, DAO, Room?** SQLite menyimpan tabel fisik; Entity memetakan record; DAO mendefinisikan query; Room menghubungkan Entity/DAO dengan SQLite serta memberi pemeriksaan skema dan antarmuka Kotlin.
3. **Mengapa Ubah tidak menambah record?** Intent membawa ID, Repository membaca record ber-ID tersebut, membuat `copy` dengan ID/waktu lama, dan memanggil `@Update`, bukan `@Insert`.
4. **Rotasi vs force-stop?** Rotasi memulihkan state UI View dari saved instance state; force-stop hanya mempertahankan data yang benar-benar disimpan di Room/SharedPreferences, bukan teks form yang belum tersimpan.
5. **Alur Simpan?** Tombol Form → validasi ViewModel/Repository → Room DAO insert/update → SQLite → Flow Room memancarkan perubahan → ViewModel → daftar/angka di layar.
6. **Satu masalah UI/UX diperbaiki?** Isi berdasarkan pengujian aktual. Contoh kandidat: ketika keyboard muncul pada form, cek apakah tombol Simpan tetap terjangkau; jika gagal, catat perbaikannya. Jangan mengklaim temuan yang belum dibuktikan.
7. **Perubahan kecil validasi?** Ubah batas judul pada `CatatanRepository.validasi()` dan selaraskan hint serta `android:maxLength` di `activity_form.xml`, lalu ulangi U02 dan U03.
