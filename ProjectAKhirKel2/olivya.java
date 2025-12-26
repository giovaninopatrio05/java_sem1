public class olivya {

    ///========================  Awal kode program Milik olivya ======================== 
    // Variabel global
    private static double p_olivya, l_olivya, t_olivya; // Volume balok
    private static double s_olivya; // Keliling belah ketupat
    private static double r_olivya; // Luas permukaan bola

    // Fungsi menghitung keliling belah ketupat
    public static double kelilingBelahKetupat(double s) {
        System.out.println("\nFungsi menghitung Keliling Belah Ketupat");
        return 4 * s;
    }


    // Fungsi menghitung luas permukaan bola
    public static double luasPermukaanBola(double r) {
        System.out.println("\nFungsi menghitung Luas Permukaan Bola");
        return 4 * Math.PI * r * r;
    }

    // Input data
    public static void inputDataolivya() {
        try {
            System.out.println("\n--- Memasukkan data Keliling Belah Ketupat ---");
            System.out.print("Masukkan Panjang Sisi Belah Ketupat: ");
            s_olivya = Double.parseDouble(main.scanner.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid. Harap masukkan angka.");
            p_olivya = l_olivya = t_olivya = s_olivya = r_olivya = 0;
        }
    }

    // Proses dan output
    public static void prosesDataolivya() {
        System.out.println("\n--- Hasil Perhitungan Proyek olivya ---");

        double hasilKelilingBK = kelilingBelahKetupat(s_olivya);
        System.out.println("Keliling Belah Ketupat\t: " + hasilKelilingBK);

    }

    public static void proyekolivya() {
        System.out.println("\n-=* Menu Aplikasi yang dibuat oleh *=-");
        System.out.println("Nama\t: olivya ");
        System.out.println("NIM\t: Nim pembuat");
        System.out.println("Kelas\t: B");

        inputDataolivya();
        prosesDataolivya();
    }
    ///======================== Akhir kode program Milik olivya ======================== 
}
