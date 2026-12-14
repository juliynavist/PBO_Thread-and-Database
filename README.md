# Java Coding Practice - Thread and Database

**NIM:** F1D02510064
**Nama:** Lale Julliesti Ayuningkusuma

## Deskripsi
Aplikasi GUI Swing untuk CRUD data mahasiswa (tabel `students`) ke MySQL (XAMPP) memakai JDBC (MySQL Connector/J).
Operasi database dijalankan di thread terpisah, lalu hasilnya ditampilkan ke GUI lewat `SwingUtilities.invokeLater`.

## Struktur
- `Student.java` : model data
- `DBUtil.java` : koneksi database
- `StudentDAO.java` : CRUD memakai PreparedStatement, transaction (commit/rollback), ResultSet
- `StudentGUI.java` : tampilan GUI + thread

## Pola Thread
Klik tombol -> disable tombol -> label "Saving..." -> database di thread -> invokeLater -> update tabel, label "Done", enable tombol.

## Cara Menjalankan
1. Start MySQL di XAMPP.
2. Buat database dan tabel:
   ```sql
   CREATE DATABASE belajar;
   USE belajar;
   CREATE TABLE students (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(50), age INT);
   ```
3. Taruh `mysql-connector-j-x.x.x.jar` di folder `lib`, lalu tambahkan ke Java Projects > Referenced Libraries.
4. Run `StudentGUI.java` (Run Java).

## Screenshot
## Screenshot

### 1. Tampilan awal
![awal](screenshots/1_awal.png)

### 2. Add data
![add](screenshots/2_add.png)

### 3. Saat Saving... (tombol disable)
![saving](screenshots/3_saving.png)

### 4. Update data
![update](screenshots/4_update.png)

### 5. Saat Deleting... (tombol disable)
![deleting](screenshots/5_deleting.png)

### 6. Setelah Delete
![delete](screenshots/6_delete.png)

### 7. Data di phpMyAdmin
![phpmyadmin](screenshots/7_PHPMyAdmin.png)

### 8. Data di MySQL (XAMPP)
![mysql](screenshots/8_MySQLXAMPP.png)