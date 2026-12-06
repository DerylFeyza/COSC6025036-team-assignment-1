// Mata Kuliah : COSC6025036 - Data Structures and Algorithm Analysis
// Tugas       : Team Assignment 1
// Program     : sistem manajemen playlist musik 

// Group 3:
// 1. Muhammad Deryl Feyza        - 2902869771
// 2. Adinda Maria Viorina Patta  - 2902863175
// 3. Reva Berliani Nisa          - 2902839573
// 4. Felix                       - 2902701533
// 5. Ericedward Damanik          - 3002975670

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

// Class Admin (Bagian 2 - Adinda) akan mewarisi class User di sini

// Class Member (Bagian 3 - Reva) akan mewarisi class User di sini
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
        // Implementasi menu dan pemanggilan Admin & Member oleh bagian 5
    }
}
