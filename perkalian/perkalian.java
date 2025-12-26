public class perkalian {
    public static void main(String[] args) {
        System.out.println("===============================================");
        System.out.println("         TABEL PERKALIAN 1 - 10");
        System.out.println("===============================================\n");

        for (int i = 1; i <= 10; i++) { // baris (angka pertama)
            for (int j = 1; j <= 10; j++) { // kolom (angka kedua)
                System.out.printf("| %2d x %2d = %3d ", i, j, (i * j));
            }
            System.out.println("|"); // tutup baris
        }

        System.out.println("\n===============================================");
    }
}
