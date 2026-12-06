# Jobdesk Team Assignment 1

**Mata Kuliah:** COSC6025036 — Data Structures and Algorithm Analysis  
**Tugas:** R1/TK1 — Introduction to OOP & Data Structures

## Anggota dan Urutan Pengerjaan

| Urutan | Nama                       | NIM          | Bagian                                    |
| :----: | -------------------------- | ------------ | ----------------------------------------- |
| **1**  | Muhammad Deryl Feyza       | `2902869771` | Class `Lagu` dan class `User`             |
| **2**  | Adinda Maria Viorina Patta | `2902863175` | Class `Admin` dan array playlist          |
| **3**  | Reva Berliani Nisa         | `2902839573` | Class `Member` dan polymorphism           |
| **4**  | Ericedward Damanik         | `3002975670` | Main program, screenshot, dan pengumpulan |

> Urutan di atas adalah urutan pengerjaan: Deryl **\>** Adinda **\>** Reva **\>** Ericedward.  
> Semakin awal urutannya, semakin awal bagian tersebut dikerjakan.

## Pembagian Tugas

### 1. Muhammad Deryl Feyza — `2902869771`

**Bagian:** Class `Lagu` (30%) dan class `User` sebagai parent.

- Membuat class `Lagu` dengan atribut `judul`, `artis`, dan `durasi`.

- Atribut dibuat `private`, lalu diakses melalui getter dan setter.

- Membuat constructor dan method `tampilkanInfo()`.

- Membuat class `User` sebagai parent untuk `Admin` dan `Member`.

- Menyiapkan file `PlaylistOOP.java` dan identitas kelompok di bagian atas.

- Penjelasan inheritance dan polymorphism (25%).

- Menjelaskan penggunaan `extends` dan `super`.

- Menjelaskan method overriding dan polymorphism.

- Memberikan contoh dari class `Admin` dan `Member`.

- Menghubungkan penjelasan dengan kode yang sudah dibuat.

**Dependensi:** tidak ada, dikerjakan paling awal.

**Dibutuhkan oleh:** Adinda, Reva, Felix, dan Ericedward.

### 2. Adinda Maria Viorina Patta — `2902863175`

**Bagian:** Class `Admin` dan pengelolaan array playlist (bagian dari 45%).

- Membuat class `Admin` yang mewarisi `User`.

- Membuat method untuk menambahkan lagu ke array.

- Membuat method untuk menampilkan daftar lagu.

- Meng-override method `tampilkanAkses()`.

- Menyiapkan array `Lagu\[\]` dan jumlah lagu yang tersimpan.

**Dependensi:** Deryl — membutuhkan class `Lagu` dan `User`.

**Dibutuhkan oleh:** Reva dan Ericedward.

### 3. Reva Berliani Nisa — `2902839573`

**Bagian:** Class `Member` dan polymorphism (bagian dari 45%).

- Membuat class `Member` yang mewarisi `User`.

- Membuat method untuk melihat daftar lagu.

- Membuat method untuk mencari lagu berdasarkan judul.

- Membuat method untuk menghitung rata-rata durasi lagu.

- Meng-override method `tampilkanAkses()`.

- Membuat contoh polymorphism dengan variabel bertipe `User`.

**Dependensi:** Deryl — membutuhkan `Lagu` dan `User`; Adinda — membutuhkan array playlist.

**Dibutuhkan oleh:** Felix dan Ericedward.

### 4. Ericedward Damanik — `3002975670`

**Bagian:** Main program, identitas, screenshot, dan pengumpulan.

- Membuat method `main` dan menu untuk memanggil `Admin` dan `Member`.

- Memastikan identitas kelompok sudah ada di bagian atas file.

- Menjalankan program dan mengambil screenshot hasil eksekusi.

- Menyiapkan link GitHub/Replit.

- Mengumpulkan file `.java`, screenshot, dan link ke LMS.

**Dependensi:** Deryl, Adinda, Reva, dan Felix — semua bagian harus sudah selesai.

**Dibutuhkan oleh:** tidak ada, karena ini tahap akhir.

## Tabel Dependensi

| Pengerja   | Bagian                                | Tergantung pada     |
| ---------- | ------------------------------------- | ------------------- |
| Deryl      | `Lagu`, `User`                        | —                   |
| Adinda     | `Admin`, array playlist               | Deryl               |
| Reva       | `Member`, polymorphism                | Deryl, Adinda       |
| Deryl      | Penjelasan inheritance & polymorphism | Deryl, Adinda, Reva |
| Ericedward | Main program, screenshot, pengumpulan | Deryl, Adinda, Reva |

## Catatan

- Setiap anggota menulis komentar pada fungsi yang dibuatnya.

- Semua class disatukan dalam file `PlaylistOOP.java`.

- Yang dikumpulkan: file `.java`, screenshot hasil eksekusi, link GitHub/Replit, dan upload ke LMS.

## Form AI

Form AI sudah diisi pada file:

`AI\_Usage\_Declaration\_Form\_EN - MDerylFeyza (Filled).docx`

| Bagian                                   | Memakai AI? | Tool              | Key Prompt                                                                                       |
| ---------------------------------------- | :---------: | ----------------- | ------------------------------------------------------------------------------------------------ |
| Idea and content discussion              |   **Yes**   | ChatGPT, DeepSeek | Help plan a fair 5-person jobdesk for the OOP playlist assignment and map the task dependencies. |
| Text/Script generation                   |     No      | —                 | —                                                                                                |
| Image/Video/Graphics generation          |     No      | —                 | —                                                                                                |
| Translation, grammar, and spelling check |     No      | —                 | —                                                                                                |
| Others                                   |     No      | —                 | —                                                                                                |
