import java.util.Scanner; 
// Mengimpor class Scanner untuk mengambil input dari keyboard

public class gio {

    ///======================== Awal Kode Program Milik Gio ========================

    // Membuat objek Scanner agar program bisa menerima input dari pengguna
    // static digunakan supaya Scanner bisa dipakai di semua method
    static Scanner scanner = new Scanner(System.in);

    // Variabel global untuk menyimpan berat dan tinggi badan
    // Menggunakan tipe double karena nilainya bisa desimal
    private static double berat_gio;   // Menyimpan berat badan dalam kilogram
    private static double tinggi_gio;  // Menyimpan tinggi badan dalam meter

    // Method untuk menghitung BMI (Body Mass Index)
    // Parameter: berat (kg) dan tinggi (m)
    // Return: nilai BMI
    public static double hitungBMI(double berat, double tinggi) {
        System.out.println("\nFungsi menghitung BMI (Body Mass Index)");
        
        // Rumus BMI = berat badan / (tinggi badan x tinggi badan)
        return berat / (tinggi * tinggi);
    }

    // Method untuk menerima input data dari pengguna
    public static void inputDatagio() {
        try {
            System.out.println("\n--- Input Data Perhitungan BMI ---");

            // Meminta pengguna memasukkan berat badan
            System.out.print("Masukkan Berat Badan (kg)   : ");
            berat_gio = Double.parseDouble(scanner.nextLine());

            // Meminta pengguna memasukkan tinggi badan
            System.out.print("Masukkan Tinggi Badan (m)  : ");
            tinggi_gio = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {
            // Menangani kesalahan jika input bukan angka
            System.out.println("Input tidak valid! Harus berupa angka.");

            // Jika terjadi error, nilai di-set ke 0
            berat_gio = tinggi_gio = 0;
        }
    }

    // Method untuk memproses data BMI dan menampilkan hasilnya
    public static void prosesDatagio() {
        System.out.println("\n--- Hasil Perhitungan BMI ---");

        // Memanggil method hitungBMI untuk menghitung nilai BMI
        double bmi = hitungBMI(berat_gio, tinggi_gio);

        // Menampilkan nilai BMI dengan 2 angka di belakang koma
        System.out.printf("Nilai BMI : %.2f\n", bmi);

        // Menentukan kategori BMI berdasarkan nilai yang didapat
        if (bmi < 18.5) {
            System.out.println("Kategori  : Kurus");
        } else if (bmi < 25) {
            System.out.println("Kategori  : Normal");
        } else if (bmi < 30) {
            System.out.println("Kategori  : Gemuk");
        } else {
            System.out.println("Kategori  : Obesitas");
        }
    }

    // Method utama proyek yang mengatur jalannya aplikasi
    public static void proyekgio() {

        // Menampilkan judul aplikasi dan identitas pembuat
        System.out.println("===================================");
        System.out.println("   APLIKASI PERHITUNGAN BMI");
        System.out.println("===================================");
        System.out.println("Nama  : Gio Vani Nopatrio");
        System.out.println("NIM   : (25010110106)");
        System.out.println("Kelas : (B ILKOM)");

        // Memanggil method input data
        inputDatagio();

        // Memanggil method proses perhitungan BMI
        prosesDatagio();
    }

    // Method main sebagai titik awal program dijalankan
    public static void main(String[] args) {

        // Memanggil method proyekgio untuk menjalankan seluruh program
        proyekgio();
    }

    ///======================== Akhir Kode Program Milik Gio ========================
}
