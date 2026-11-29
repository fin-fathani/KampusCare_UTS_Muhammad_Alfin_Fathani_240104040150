-- Skema logis; tabel sesungguhnya dikelola otomatis Room/SQLite.
CREATE TABLE IF NOT EXISTS catatan (
    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
    judul TEXT NOT NULL,
    kategori TEXT NOT NULL,
    lokasi TEXT NOT NULL,
    deskripsi TEXT NOT NULL,
    waktuDibuat INTEGER NOT NULL
);
-- DAO: SELECT terbaru/terlama dengan secondary ordering id.
