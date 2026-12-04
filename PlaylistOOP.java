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

// Class utama untuk menjalankan program 
public class PlaylistOOP {
    public static void main(String[] args) {
        // Implementasi menu dan pemanggilan Admin & Member oleh bagian 5
    }
}
