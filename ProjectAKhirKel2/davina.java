public class davina {

    ///========================  Awal kode program Milik Davina ======================== 

    // ========================
    // Variabel Global
    // ========================
    // Variabel ini digunakan untuk menyimpan nilai jari-jari dan tinggi kerucut
    // static digunakan agar bisa diakses oleh semua method di dalam class ini
    private static double r_davina;              // Jari-jari kerucut
    private static double tinggiKerucut_davina; // Tinggi kerucut

    // ========================
    // Fungsi Volume Kerucut
    // ========================
    // Fungsi ini bertugas untuk menghitung volume kerucut
    // Parameter:
    // r -> jari-jari kerucut
    // t -> tinggi kerucut
    // Rumus: V = 1/3 × π × r² × t
    // Fungsi mengembalikan nilai berupa double
    public static double volumeKerucut(double r, double t) {
        System.out.println("\nFungsi menghitung Volume Kerucut");
        return (1.0 / 3.0) * Math.PI * r * r * t;
    }

    // ========================
    // Prosedur Input Data
    // ========================
    // Prosedur ini berfungsi untuk mengambil input dari pengguna
    // Data yang dimasukkan adalah jari-jari dan tinggi kerucut
    // Tidak mengembalikan nilai (void)
    public static void inputDatadavina() {
        try {
            System.out.println("\n--- Memasukkan Data Volume Kerucut ---");

            // Meminta pengguna memasukkan jari-jari kerucut
            System.out.print("Masukkan Jari-jari Kerucut (r): ");
            r_davina = Double.parseDouble(main.scanner.nextLine());

            // Meminta pengguna memasukkan tinggi kerucut
            System.out.print("Masukkan Tinggi Kerucut (t): ");
            tinggiKerucut_davina = Double.parseDouble(main.scanner.nextLine());

        } catch (NumberFormatException e) {
            // Menangani kesalahan jika input bukan angka
            System.out.println("Input tidak valid. Harap masukkan angka.");
            r_davina = tinggiKerucut_davina = 0;
        }
    }

    // ========================
    // Prosedur Proses & Output
    // ========================
    // Prosedur ini berfungsi untuk:
    // 1. Memanggil fungsi volumeKerucut
    // 2. Menampilkan hasil perhitungan ke layar
    public static void prosesDatadavina() {
        System.out.println("\n--- Hasil Perhitungan Proyek Davina ---");

        // Memanggil fungsi volumeKerucut
        double hasilVolumeKerucut = volumeKerucut(r_davina, tinggiKerucut_davina);

        // Menampilkan hasil volume kerucut
        System.out.println("Volume Kerucut : " + hasilVolumeKerucut);
    }

    // ========================
    // Prosedur Utama Proyek
    // ========================
    // Prosedur ini merupakan pengatur alur program
    // Menampilkan identitas, lalu memanggil input dan proses data
    public static void proyekdavina() {
        System.out.println("\n-=* Aplikasi Perhitungan Volume Kerucut *=-");
        System.out.println("Nama\t: Davina Putri Widiastuti");
        System.out.println("NIM\t: 25010110102");
        System.out.println("Kelas\t: B");

        // Memanggil prosedur input data
        inputDatadavina();

        // Memanggil prosedur proses dan output
        prosesDatadavina();
    }

    ///======================== Akhir kode program Milik Davina ======================== 
}
