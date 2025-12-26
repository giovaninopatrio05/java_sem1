import java.util.ArrayList;
import java.util.Scanner;

///Kode program ini TempProyekAkhirKelompokN, sebagai tahap 3
public class main {

	/// Ini Main Program dari Aplikasi
	public static void main(String[] args) {
		
		int pilihan = 0;
		// Loop utama program agar menu terus tampil sampai pengguna memilih keluar.
		do {
			tampilkanMenu();
			try {
				pilihan = Integer.parseInt(scanner.nextLine()); 
				prosesPilihan(pilihan);
			} catch (NumberFormatException e) {
				System.out.println("Input tidak valid. Harap masukkan angka.");
			}
		} while (pilihan != 0);
		
		scanner.close(); // Menutup scanner setelah loop selesai dan program berakhir.
	}
	
	// ArrayList digunakan untuk menyimpan data string. (Variabel ini tidak digunakan dalam kode yang diberikan, tapi tetap dipertahankan)
	private static ArrayList<String> dataList = new ArrayList<>();
	public static Scanner scanner = new Scanner(System.in);
	
	
	///Tamplate Menu Apliasi Proyek Kelompok
	private static void tampilkanMenu() {
		System.out.println("\n-=* Menu Aplikasi Sederhana Kelompok N *=-");
		System.out.println(" 1. Aplikasi Proyek gio;");
		System.out.println(" 2. Aplikasi Proyek alfi;");
		System.out.println(" 3. Aplikasinya davina ");
		System.out.println(" 4. Aplikasinya olivya ");
		System.out.println(" 0. Keluar Aplikasi");
		System.out.print("Masukan nomor untuk memilih: ");
	}
	
	///Logika pilihan Menu
	private static void prosesPilihan(int pilihan) {
		switch (pilihan) {
			case 1:
				gio.proyekgio();
				break;
			case 2:
				alfi.proyekalfi();
				break;
			case 3:
                davina.proyekdavina();
                break;
			case 4:
                olivya.proyekolivya();
                break;
			case 5:
				break;
			case 0:
				System.out.println("Terima kasih, program berakhir.");
				break;
			default:
				System.out.println("\n-=* Pilihan Anda tidak valid. Silakan coba lagi. *=-\n");
		}
	}
	
	



}
