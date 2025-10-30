# 🕹️ TP6DPBO2425C1 – Flappy Bird Java

## 🧾 Janji
Saya **Muhammad Rizkiana Pratama** dengan **NIM 2404421** mengerjakan **Tugas Praktikum 6** dalam mata kuliah **Desain dan Pemrograman Berorientasi Objek (DPBO)**.  
Untuk keberkahan-Nya, saya tidak akan melakukan kecurangan seperti yang telah dispesifikasikan.  
**Aamiin.**

---

## 🐥 Deskripsi Singkat

Game **Flappy Bird** ini dibangun menggunakan konsep **Object-Oriented Programming (OOP)** dengan prinsip **modular design**.  
Setiap bagian program — seperti logika permainan, tampilan, dan entitas — memiliki fungsi yang spesifik, mudah dikembangkan, dan terorganisir dengan baik.

---

## ⚙️ Desain Program (Konsep OOP)

Program ini menerapkan prinsip **OOP** dengan pembagian kelas yang jelas sesuai tanggung jawabnya.

---

### 🟩 App.java
**Peran:** Entry point utama aplikasi.  

**Fungsi utama:**
- Membuat objek `JFrame` (window utama).
- Menampilkan panel `Menu` pertama kali.
- Mengatur ukuran dan pengaturan frame (360x640).
- Menangani pergantian dari `Menu` ke gameplay (`Logic + View`).

---

### 🟦 Menu.java
**Peran:** Menampilkan menu utama game.  

**Fungsi utama:**
- Menampilkan background dan teks “FLAPPY BIRD” dengan font kustom.
- Menyediakan dua tombol:
  - **Start** → Memulai permainan.
  - **Quit** → Menutup aplikasi.
- Mengatur event handler tombol menggunakan `ActionListener`.
- Menginisialisasi kembali game (`Logic`) saat tombol Start ditekan.

---

### 🟨 Logic.java
**Peran:** Mengatur seluruh **logika permainan**.  

**Fungsi utama:**
- Menjalankan timer utama (`gameloop`) untuk update posisi (60 FPS).
- Mengatur gravitasi dan pergerakan burung (`Player`).
- Mengelola daftar pipa (`ArrayList<Pipe>`).
- Menangani input dari keyboard:
  - **SPACE** → Mulai / loncat.
  - **R** → Restart.
  - **M** → Kembali ke menu.
- Mengecek tabrakan antara `Player` dan `Pipe`.
- Menyimpan skor dan status game (berjalan, mulai, game over).

---

### 🟥 View.java
**Peran:** Panel tampilan game (bagian yang digambar ke layar).  

**Fungsi utama:**
- Menggambar background, burung, dan pipa menggunakan `Graphics`.
- Menampilkan label skor di tengah atas.
- Menampilkan teks tambahan:
  - “Press SPACE to Start”
  - “GAME OVER”
- Mengatur posisi label skor agar selalu di tengah panel.
- Menggunakan font khusus dari `FontLoader`.

---

### 🟪 Player.java
**Peran:** Representasi karakter burung (entitas utama).  

**Fungsi utama:**
- Menyimpan posisi `(x, y)`, kecepatan, dan ukuran burung.
- Mengatur gambar burung (`bird.png`).
- Menyediakan metode:
  - `draw(Graphics g)` → menggambar burung.
  - `jump()` → mengubah kecepatan vertikal saat menekan SPACE.
  - `update()` → memperbarui posisi berdasarkan gravitasi.

---

### 🟫 Pipe.java
**Peran:** Representasi objek pipa (halangan).  

**Fungsi utama:**
- Menyimpan posisi `(x, y)`, lebar, tinggi, dan orientasi (atas/bawah).
- Mengatur gambar (`upperPipe.png` / `lowerPipe.png`).
- Bergerak ke kiri seiring waktu.
- Menyediakan metode:
  - `draw(Graphics g)` → menggambar pipa.
  - `update()` → menggeser posisi pipa.
  - `getBounds()` → memberikan area tabrakan (`Rectangle`).

---

### ⚪ FontLoader.java
**Peran:** Memuat font khusus Flappy Bird agar tampilan lebih menarik.  

**Fungsi utama:**
- Membaca file `FlappyBirdy.ttf` dari folder `assets/`.
- Mengembalikan objek `Font` agar bisa digunakan di label dan teks.
- Menyediakan fallback ke font standar (misal: Arial) jika font gagal dimuat.

---

## 🔄 Penjelasan Alur Program

### 🟢 1. Program Dimulai (`App.java`)
- Membuat jendela utama (`JFrame`) berukuran 360x640.
- Menampilkan panel awal `Menu`.

---

### 🟡 2. Menu Utama (`Menu.java`)
- Menampilkan background dan font kustom (`FlappyBirdy.ttf`).
- Menampilkan teks **"FLAPPY BIRD"** di tengah layar.
- Dua tombol:
  - **START** → Memulai game.
  - **QUIT** → Menutup aplikasi.
- Saat tombol **START** ditekan:
  - Panel `Menu` dihapus.
  - Membuat instance `Logic` dan `View`.
  - Menampilkan panel gameplay.

---

### 🔵 3. Logika Game (`Logic.java`)
Menangani seluruh mekanisme permainan:
- **Gravitasi:** Membuat burung jatuh secara bertahap.
- **Input Keyboard:**
  - SPACE → Burung melompat / memulai game.
  - R → Reset game.
  - M → Kembali ke menu.
- **Spawn pipa:** Setiap 1,5 detik muncul sepasang pipa (atas dan bawah).
- **Skor:** Bertambah setiap burung berhasil melewati sepasang pipa.
- **Game Over:** Terjadi jika:
  - Burung menabrak pipa.
  - Burung jatuh ke bawah layar.
- Timer (`gameloop`) berjalan dengan interval 60 FPS (sekitar 16 ms per frame) untuk memperbarui posisi dan menggambar ulang tampilan.

---

### 🟣 4. Tampilan Game (`View.java`)
Menangani visualisasi gameplay:
- Menggambar background, burung, dan pipa.
- Menampilkan skor di tengah atas.
- Menampilkan teks:
  - “Press SPACE to Start” sebelum game dimulai.
  - “GAME OVER” setelah kalah.
- Label skor menggunakan font `FlappyBirdy.ttf`.

---

### 🔴 5. Reset & Menu
Setelah game over, pemain dapat:
- Tekan **R** → Restart game dari awal.
- Tekan **M** → Kembali ke menu utama.

---

## 📸 Dokumentasi

https://github.com/user-attachments/assets/d6a8d804-683c-4a1f-81e8-34b5efe9defe


