public class alfi {

    ///========================  Awal kode program Milik alfi ======================== 

    // ========================
    // Variabel Global
    // ========================
    // Variabel ini digunakan untuk menyimpan nilai a, x, dan b
    // static digunakan agar variabel bisa diakses oleh semua method
    private static double a_alfi; // Koefisien
    private static double x_alfi; // Variabel x
    private static double b_alfi; // Konstanta

    // ========================
    // Fungsi Rumus Aljabar
    // ========================
    // Fungsi ini berfungsi untuk menghitung persamaan aljabar
    // Rumus yang digunakan: y = a * x + b
    // Parameter:
    // a -> koefisien
    // x -> variabel
    // b -> konstanta
    // Fungsi ini mengembalikan nilai y
    public static double hitungAljabar(double a, double x, double b) {
        System.out.println("\nFungsi menghitung Rumus Aljabar (y = ax + b)");
        return (a * x) + b;
    }

    // ========================
    // Prosedur Input Data
    // ========================
    // Prosedur ini berfungsi untuk menerima input nilai a, x, dan b dari pengguna
    // Tidak mengembalikan nilai (void)
    public static void inputDataalfi() {
        try {
            System.out.println("\n--- Memasukkan Data Rumus Aljabar ---");

            // Input nilai koefisien a
            System.out.print("Masukkan nilai a (koefisien): ");
            a_alfi = Double.parseDouble(main.scanner.nextLine());

            // Input nilai variabel x
            System.out.print("Masukkan nilai x (variabel): ");
            x_alfi = Double.parseDouble(main.scanner.nextLine());

            // Input nilai konstanta b
            System.out.print("Masukkan nilai b (konstanta): ");
            b_alfi = Double.parseDouble(main.scanner.nextLine());

        } catch (NumberFormatException e) {
            // Menangani kesalahan jika input bukan angka
            System.out.println("Input tidak valid. Harap masukkan angka.");
            a_alfi = x_alfi = b_alfi = 0;
        }
    }

    // ========================
    // Prosedur Proses & Output
    // ========================
    // Prosedur ini berfungsi untuk memproses data dan menampilkan hasil perhitungan
    public static void prosesDataalfi() {
        System.out.println("\n--- Hasil Perhitungan Proyek alfi ---");

        // Memanggil fungsi hitungAljabar
        double hasil = hitungAljabar(a_alfi, x_alfi, b_alfi);

        // Menampilkan hasil perhitungan
        System.out.println("Hasil perhitungan y = ax + b adalah : " + hasil);
    }

    // ========================
    // Prosedur Utama Proyek
    // ========================
    // Prosedur ini mengatur jalannya program secara keseluruhan
    // Menampilkan identitas, input data, lalu menampilkan hasil
    public static void proyekalfi() {
        System.out.println("\n-=* Aplikasi Perhitungan Rumus Aljabar *=-");
        System.out.println("Nama\t: alfi");
        System.out.println("NIM\t: 25010110196");
        System.out.println("Kelas\t: B");

        // Memanggil prosedur input
        inputDataalfi();

        // Memanggil prosedur proses dan output
        prosesDataalfi();
    }

    ///======================== Akhir kode program Milik alfi ======================== 
}
