# Rencana bukti screenshot minimal tanpa pengulangan

Screenshot diambil **dari hasil uji asli**, bukan dari gambar contoh. Satu gambar boleh dijadikan bukti beberapa pengujian, tetapi jangan mengambil ulang halaman yang sama tanpa perubahan berarti.

| No | Nama file yang disarankan | Cakupan bukti | Keterangan waktu pengambilan |
|---|---|---|---|
| 01 | 01_beranda_kosong.png | Layar Beranda; angka 0; kondisi awal U01 | Sebelum data ditambah |
| 02 | 02_form_validasi_gagal.png | Layar Form; validasi U02; input tidak hilang | Tekan Simpan pada isian tidak valid |
| 03 | 03_daftar_lima_catatan.png | Layar Daftar; RecyclerView; 5 catatan dan 3 kategori U03/U04 | Setelah membuat lima catatan |
| 04 | 04_rincian_id.png | Layar Rincian; navigasi/ID U05; waktu dibuat; tombol Ubah/Hapus | Buka salah satu catatan |
| 05 | 05_form_ubah_terisi.png | Layar Form Ubah; Intent membawa ID; U06 (sebelum simpan) | Klik Ubah dari rincian |
| 06 | 06_hasil_ubah_tetap_id.png | Bukti perubahan U06 dan ID sama (bandingkan 04) | Setelah simpan perubahan |
| 07 | 07_dialog_hapus.png | Dialog konfirmasi dan Batal U07; aksi U08 | Sebelum tekan Hapus/Batal; tambahkan hasil terhapus pada tabel uji |
| 08 | 08_pengaturan_urutan.png | Layar Pengaturan; SharedPreferences U09; identitas | Memilih Terlama dahulu |
| 09 | 09_bukti_reopen.png | Persistensi Room/preferensi U10, daftar setelah force stop | Screenshot setelah buka ulang, tanpa hapus data |
| 10 | 10_form_rotasi.png | Input tetap ada U11; landscape/responsif U13 | Saat form setengah diisi lalu rotasi |
| 11 | 11_keyboard_font_besar.png | Keyboard terbuka + font besar U13 | Atur font besar dan munculkan keyboard |
| 12 | 12_airplane_mode.png | Fungsi offline U14 | Mode pesawat aktif dan simpan berhasil |
| 13 | 13_build_dan_struktur.png | Build success, susunan folder dan source Praktikum 01 | Android Studio (bila muat dalam 1 gambar) |
| 14 | 14_room_viewmodel_logcat.png | Entity/DAO/Repository/ViewModel dan lifecycle Logcat | Android Studio, bila terlihat secara jelas; jika tidak, gunakan pembahasan kode, jangan screenshot duplikat |

**U12** navigasi & Back, **U15** ID tak ditemukan, serta bagian pemeriksaan U07/U08/U14 lebih jelas dicatat sebagai hasil aktual pada tabel pengujian; bukti tambahan hanya bila diperlukan atau diminta dosen. **Lima layar wajib** tercakup oleh 01, 03, 04, 02/05, 08. 13–14 bersifat pendukung dan bukan pengganti bukti uji perilaku. Jumlah ideal 12–14 screenshot unik, bukan 15 screenshot satu per pengujian.
