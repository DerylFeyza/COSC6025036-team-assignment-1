// Mata Kuliah : COSC6025036 - Data Structures and Algorithm Analysis
// Tugas       : Team Assignment 1
// Program     : sistem manajemen playlist musik 

// Group 3:
// 1. Muhammad Deryl Feyza        - 2902869771
// 2. Adinda Maria Viorina Patta  - 2902863175
// 3. Reva Berliani Nisa          - 2902839573
// 4. Ericedward Damanik          - 3002975670

import java.util.Scanner;

// Class Lagu merepresentasikan satu objek lagu dalam playlist dengan menerapkan enkapsulasi
class Lagu {
    private String judul;
    private String artis;
    private double durasi;

    // Constructor untuk menginisialisasi atribut judul, artis, dan durasi lagu
    public Lagu(String judul, String artis, double durasi) {
        this.judul = judul;
        this.artis = artis;
        this.durasi = durasi;
    }

    // Getter dan Setter (Enkapsulasi) 

    // Mengembalikan judul lagu
    public String getJudul() {
        return judul;
    }

    // Mengubah judul lagu
    public void setJudul(String judul) {
        this.judul = judul;
    }

    // Mengembalikan nama artis lagu
    public String getArtis() {
        return artis;
    }

    // Mengubah nama artis lagu
    public void setArtis(String artis) {
        this.artis = artis;
    }

    // Mengembalikan durasi lagu (menit)
    public double getDurasi() {
        return durasi;
    }

    // Mengubah durasi lagu dan validasi harus bernilai lebih dari 0
    public void setDurasi(double durasi) {
        if (durasi > 0) {
            this.durasi = durasi;
        }
    }

    // Menampilkan informasi lengkap lagu
    public void tampilkanInfo() {
        System.out.println("Judul  : " + judul);
        System.out.println("Artis  : " + artis);
        System.out.println("Durasi : " + durasi + " Menit");
    }
}

// Class User sebagai parent class untuk Admin dan Member (inheritance & polymorphism)
class User {
    protected String nama;

    // Constructor untuk menginisialisasi nama pengguna (dipanggil child class melalui super)
    public User(String nama) {
        this.nama = nama;
    }

    // Getter dan Setter (Enkapsulasi) 

    // Mengembalikan nama pengguna
    public String getNama() {
        return nama;
    }

    // Mengubah nama pengguna
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Method untuk menampilkan hak akses default pengguna, akan di-override oleh Admin dan Member
    public void tampilkanAkses() {
        System.out.println("User " + nama + " memiliki akses pada sistem playlist.");
    }
}

class Admin extends User {

    /**
     * Constructor Admin memanggil constructor superclass User menggunakan super().
     */
    public Admin(String nama) {
        super(nama);
    }

    /**
     * Implementasi Polymorphism: menampilkan hak akses khusus Admin Playlist.
     */
    @Override
    public void tampilkanAkses() {
        System.out.println("\n=== HAK AKSES ADMIN PLAYLIST ===");
        System.out.println("Nama Admin : " + getNama());
        System.out.println("Hak Akses  : Menambahkan lagu baru & melihat daftar lagu tersimpan.");
    }

    /**
     * Menambahkan objek Lagu baru ke dalam array playlist.
     * Logika: mengecek apakah kapasitas array masih tersedia; jika ya, simpan lagu
     * pada indeks jumlahLagu lalu naikkan nilai jumlahLagu sebesar 1.
     *
     * @param daftarLagu array penyimpan objek Lagu
     * @param jumlahLagu jumlah lagu yang saat ini tersimpan
     * @param laguBaru   objek Lagu yang akan ditambahkan
     * @return jumlah lagu terbaru setelah penambahan
     */
    public int tambahLagu(Lagu[] daftarLagu, int jumlahLagu, Lagu laguBaru) {
        if (jumlahLagu >= daftarLagu.length) {
            System.out.println("[!] Playlist sudah penuh (maksimal " + daftarLagu.length + " lagu).");
            return jumlahLagu;
        }
        daftarLagu[jumlahLagu] = laguBaru;
        jumlahLagu++;
        System.out.println("[+] Lagu \"" + laguBaru.getJudul() + "\" berhasil ditambahkan ke playlist!");
        return jumlahLagu;
    }

    /**
     * Menampilkan seluruh daftar lagu yang tersimpan dalam array playlist.
     * Logika: melakukan iterasi dari indeks 0 hingga jumlahLagu - 1 dan mencetak
     * ringkasan tiap lagu menggunakan getter dari objek Lagu.
     */
    public void lihatDaftarLagu(Lagu[] daftarLagu, int jumlahLagu) {
        System.out.println("\n=== DAFTAR LAGU TERSIMPAN (ADMIN VIEW) ===");
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        for (int i = 0; i < jumlahLagu; i++) {
            Lagu lagu = daftarLagu[i];
            System.out.printf("%d. %s - %s [%.2f menit]%n",
                    (i + 1), lagu.getJudul(), lagu.getArtis(), lagu.getDurasi());
        }
        System.out.println("Total lagu tersimpan: " + jumlahLagu + " / " + daftarLagu.length);
    }
}

class Member extends User {

    // Constructor untuk menginisialisasi nama Member melalui superclass User
    public Member(String nama) {
        super(nama);
    }

    // Implementasi Polymorphism: override method tampilkanAkses() dari class User
    @Override
    public void tampilkanAkses() {
        System.out.println("=== Hak Akses Member: " + getNama() + " ===");
        System.out.println("1. Menelusuri daftar lagu dalam playlist");
        System.out.println("2. Melihat detail lagu tertentu");
        System.out.println("3. Menghitung rata-rata durasi lagu dalam playlist");
    }

    // Fungsi utama: menelusuri dan menampilkan seluruh daftar lagu yang tersimpan dalam array
    public void lihatDaftarLagu(Lagu[] playlist, int jumlahLagu) {
        System.out.println("\n--- Daftar Lagu Playlist ---");
        if (jumlahLagu == 0) {
            System.out.println("Playlist masih kosong.");
            return;
        }
        // Perulangan untuk menampilkan setiap objek Lagu dari index 0 hingga jumlahLagu - 1
        for (int i = 0; i < jumlahLagu; i++) {
            System.out.println((i + 1) + ". " + playlist[i].getJudul() + " - " + playlist[i].getArtis());
        }
    }

    // Fungsi utama: mencari dan menampilkan detail lagu tertentu berdasarkan judul
    public void lihatDetailLagu(Lagu[] playlist, int jumlahLagu, String judulCari) {
        boolean ditemukan = false;
        // Mencocokkan judul yang dicari dengan data di array (tidak membedakan huruf besar/kecil)
        for (int i = 0; i < jumlahLagu; i++) {
            if (playlist[i].getJudul().equalsIgnoreCase(judulCari)) {
                System.out.println("\n--- Detail Lagu ---");
                playlist[i].tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("\nLagu dengan judul \"" + judulCari + "\" tidak ditemukan.");
        }
    }

    // Fungsi utama: menghitung dan menampilkan rata-rata durasi seluruh lagu dalam playlist
    public void hitungRataRataDurasi(Lagu[] playlist, int jumlahLagu) {
        if (jumlahLagu == 0) {
            System.out.println("\nPlaylist masih kosong, rata-rata durasi tidak dapat dihitung.");
            return;
        }
        double totalDurasi = 0;
        // Menjumlahkan durasi semua lagu yang tersimpan di dalam array
        for (int i = 0; i < jumlahLagu; i++) {
            totalDurasi += playlist[i].getDurasi();
        }
        double rataRata = totalDurasi / jumlahLagu;
        System.out.printf("\nRata-rata durasi lagu dalam playlist: %.2f Menit\n", rataRata);
    }
}

// Class utama untuk menjalankan program 
public class PlaylistOOP {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Array playlist dengan kapasitas tetap dan jumlah lagu yang tersimpan
        final int KAPASITAS = 10;
        Lagu[] playlist = new Lagu[KAPASITAS];
        int jumlahLagu = 0;

        // Objek Admin dan Member yang akan digunakan pada menu
        Admin admin = new Admin("Ericedward Damanik");
        Member member = new Member("Muhammad Deryl Feyza");

        // Contoh polymorphism: variabel bertipe User menunjuk objek Admin dan Member
        User[] pengguna = { admin, member };

        // Data contoh agar fitur Member langsung dapat dicoba
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu,
                new Lagu("Cincin", "Hindia", 4.26));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu,
                new Lagu("Nina", ".Feast", 4.38));
        jumlahLagu = admin.tambahLagu(playlist, jumlahLagu,
                new Lagu("Semua Aku Dirayakan", "Nadin Amizah", 5.11));

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n===== MENU PLAYLIST MUSIK =====");
            System.out.println("1. Tampilkan hak akses pengguna");
            System.out.println("2. Admin - Tambah lagu");
            System.out.println("3. Admin - Lihat daftar lagu");
            System.out.println("4. Member - Lihat daftar lagu");
            System.out.println("5. Member - Lihat detail lagu");
            System.out.println("6. Member - Hitung rata-rata durasi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            // Validasi input menu agar program tidak error saat bukan angka
            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                System.out.println("[!] Masukkan angka menu yang valid.");
                continue;
            }
            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    // Memanggil method yang sudah di-override dari class User
                    for (User user : pengguna) {
                        user.tampilkanAkses();
                    }
                    break;

                case 2:
                    System.out.print("Judul lagu  : ");
                    String judul = scanner.nextLine();
                    System.out.print("Artis       : ");
                    String artis = scanner.nextLine();

                    double durasi = 0;
                    while (true) {
                        System.out.print("Durasi (menit): ");
                        if (scanner.hasNextDouble()) {
                            durasi = scanner.nextDouble();
                            scanner.nextLine();
                            if (durasi > 0) {
                                break;
                            }
                        } else {
                            scanner.nextLine();
                        }
                        System.out.println("[!] Durasi harus berupa angka lebih dari 0.");
                    }

                    jumlahLagu = admin.tambahLagu(playlist, jumlahLagu,
                            new Lagu(judul, artis, durasi));
                    break;

                case 3:
                    admin.lihatDaftarLagu(playlist, jumlahLagu);
                    break;

                case 4:
                    member.lihatDaftarLagu(playlist, jumlahLagu);
                    break;

                case 5:
                    if (jumlahLagu == 0) {
                        System.out.println("\nPlaylist masih kosong.");
                        break;
                    }
                    System.out.print("Masukkan judul lagu yang dicari: ");
                    String judulCari = scanner.nextLine();
                    member.lihatDetailLagu(playlist, jumlahLagu, judulCari);
                    break;

                case 6:
                    member.hitungRataRataDurasi(playlist, jumlahLagu);
                    break;

                case 0:
                    berjalan = false;
                    System.out.println("\nTerima kasih telah menggunakan program playlist musik!");
                    break;

                default:
                    System.out.println("[!] Pilihan menu tidak tersedia.");
                    break;
            }
        }

        scanner.close();
    }
}
