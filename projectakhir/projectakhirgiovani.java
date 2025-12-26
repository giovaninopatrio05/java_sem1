import java.util.ArrayList;
import java.util.Scanner;
///Kode program ini TempProyekAkhirKelompokN, sebagai tahap 3
public class projectakhirgiovani {
	// ArrayList digunakan untuk menyimpan data string. (Variabel ini tidak digunakan dalam kode yang diberikan, tapi tetap dipertahankan)
	private static ArrayList<String> dataList = new ArrayList<>();
	private static Scanner scanner = new Scanner(System.in);
	
	
	///Tamplate Menu Apliasi Proyek Kelompok
	private static void tampilkanMenu() {
		System.out.println("\n-=* Menu Aplikasi Sederhana Kelompok N *=-");
		System.out.println(" 1. Aplikasi Proyek gio;");
		System.out.println(" 2. Aplikasi Proyek mikaila;");
		System.out.println(" 3. Aplikasinya Mahasiswa 3");
		System.out.println(" 4. Aplikasinya Mahasiswa 4");
		System.out.println(" 5. Aplikasinya Mahasiswa 5");
		System.out.println(" 6. Aplikasinya Mahasiswa 6");
		System.out.println(" 0. Keluar Aplikasi");
		System.out.print("Masukan nomor untuk memilih: ");
	}
	
	///Logika pilihan Menu
	private static void prosesPilihan(int pilihan) {
		switch (pilihan) {
			case 1:
				proyekgio();
				break;
			case 2:
				proyekNopita();
				break;
			case 3:
			case 4:
			case 5:
				break;
			case 0:
				System.out.println("Terima kasih, program berakhir.");
				break;
			default:
				System.out.println("\n-=* Pilihan Anda tidak valid. Silakan coba lagi. *=-\n");
		}
	}
	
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
	
		
	///========================  Awal kode program Milik gio ======================== 
	// Variabel global untuk menyimpan input dari proyek gio
	private static double p_gio, l_gio, t_gio; // Untuk volume balok
	private static double s1_gio, s2_gio, s3_gio, s4_gio; // Untuk keliling segiempat
	private static double r_gio; // Untuk luas permukaan bola
	
	public static double kelilingPersegi(double a, double b, double c, double d){
		System.out.println("\nFungsi yang dibuat menghitung Keliling Persegi (seharusnya Keliling Segiempat sembarang)");
		return a + b + c + d;
	}
	
	public static double volumePersegi(double a, double b, double c){
		System.out.println("\nFungsi yang dibuat menghitung Volume Balok (seharusnya Volume Persegi Panjang/Balok)");
		return a * b * c;
	}

	public static double luasPermukaanBola(double r){		
		System.out.println("\nFungsi yang dibuat menghitung Luas Permukaan Bola");
		double pi = Math.PI; // Menggunakan Math.PI untuk nilai PI yang lebih akurat
		return 4 * pi * r * r;
	}	

	// Fungsi untuk mengambil input data dari keyboard untuk proyek gio
	public static void inputDatagio() {
		try {
			System.out.println("\n--- Memasukan data perhigungan Volume Balok ---");
			System.out.print("Masukkan Panjang Balok (p): ");
			p_gio = Double.parseDouble(scanner.nextLine());
			System.out.print("Masukkan Lebar Balok (l): ");
			l_gio = Double.parseDouble(scanner.nextLine());
			System.out.print("Masukkan Tinggi Balok (t): ");
			t_gio = Double.parseDouble(scanner.nextLine());
			
			System.out.println("\n--- Memasukan data perhigungan Keliling Persigi 4 ---");
			System.out.print("Masukkan Sisi 1 Segiempat: ");
			s1_gio = Double.parseDouble(scanner.nextLine());
			System.out.print("Masukkan Sisi 2 Segiempat: ");
			s2_gio = Double.parseDouble(scanner.nextLine());
			System.out.print("Masukkan Sisi 3 Segiempat: ");
			s3_gio = Double.parseDouble(scanner.nextLine());
			System.out.print("Masukkan Sisi 4 Segiempat: ");
			s4_gio = Double.parseDouble(scanner.nextLine());
			
			System.out.println("\n--- Memasukan data perhigungan Luas Permukaan Bola ---");
			System.out.print("Masukkan Jari-jari Bola (r): ");
			r_gio = Double.parseDouble(scanner.nextLine());

		} catch (NumberFormatException e) {
			System.out.println("Input tidak valid. Harap masukkan angka desimal atau integer.");
			// Reset nilai ke default jika input gagal
			p_gio = l_gio = t_gio = s1_gio = s2_gio = s3_gio = s4_gio = r_gio = 0;
		}
	}

	// Fungsi untuk memproses dan menampilkan hasil perhitungan proyek gio
	public static void prosesDatagio() {
		System.out.println("\n--- Hasil Perhitungan Proyek gio ---");

		double hasilKelilingPersegi =  kelilingPersegi(s1_gio, s2_gio, s3_gio, s4_gio);
		System.out.println("Keliling Segiempat\t: "+ hasilKelilingPersegi);
		
		double hasilVolumePersegi =  volumePersegi(p_gio, l_gio, t_gio);
		System.out.println("Volume Balok\t\t: "+ hasilVolumePersegi);

		double hasilLuasPermukaanBola =  luasPermukaanBola(r_gio);
		System.out.println("Luas Permukaan Bola\t: "+ hasilLuasPermukaanBola);
	}

	public static void proyekgio() {
		System.out.println("\n-=* Menu Aplikasi yang dibuat oleh: *=-");
		System.out.println("Nama\t: gio");
		System.out.println("Nim\t: Nim pembuat");
		System.out.println("Kelas\t: A/B/C pembuat");
		System.out.print("\n--- 1. Perhigungan Volume Balok ---");
		System.out.print("\n--- 2. Perhigungan Panjang Sisi Persegi 4 ---");
		System.out.print("\n--- 3. Perhigungan Luas Permukaan Bola ---");

		// Memanggil fungsi input dan proses secara berurutan
		inputDatagio();
		prosesDatagio();
	}		
	///======================== Akhir kode program Milik gio ======================== 

	///========================  Awal kode program Milik Nopita ======================== 
	// Variabel global untuk menyimpan data Nopita agar bisa diakses oleh berbagai fungsi
	private static int[] dataNopita;
	    // Fungsi untuk mengurutkan array (Bubble Sort)
    public static void sorting(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    // tukar data
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    // Fungsi untuk mencari data (Sequential Search)
    public static int searching(int[] data, int cari) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == cari) {
                return i; // mengembalikan index
            }
        }
        return -1; // data tidak ditemukan
    }

    // Fungsi untuk menampilkan array
    public static void tampilArray(int[] data) {
        for (int nilai : data) {
            System.out.print(nilai + " ");
        }
        System.out.println();
    }
	
	public static void simpanlDataNopita (){
        System.out.print("Masukkan jumlah data: ");
		// Menggunakan scanner global dan memastikan input adalah integer
        int n = Integer.parseInt(scanner.nextLine()); 

        dataNopita = new int[n]; // Menginisialisasi array global

        // Input data array
        System.out.println("\nMasukkan data array:");
        for (int i = 0; i < n; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            dataNopita[i] = Integer.parseInt(scanner.nextLine()); // Menggunakan scanner global
        }		
	}
	
	public static void tampilDataNopita (){
		if (dataNopita == null || dataNopita.length == 0) {
			System.out.println("Belum ada data yang disimpan.");
			return;
		}

		// Menampilkan data awal
        System.out.println("\nData sebelum diurutkan:");
        tampilArray(dataNopita); // Menggunakan array global

        // Proses sorting
        sorting(dataNopita); // Menggunakan array global

        // Menampilkan data setelah sorting
        System.out.println("Data setelah diurutkan:");
        tampilArray(dataNopita); // Menggunakan array global

        // Proses pencarian
        System.out.print("\nMasukkan data yang ingin dicari: ");
        int cari = Integer.parseInt(scanner.nextLine()); // Menggunakan scanner global

        int hasil = searching(dataNopita, cari); // Menggunakan array global

        if (hasil != -1) {
            System.out.println("Data ditemukan pada index ke-" + hasil);
        } else {
            System.out.println("Data tidak ditemukan");
        }
	}
	
	public static void proyekNopita() {
		System.out.println("\n-=* Menu Aplikasi yang dibuat oleh: *=-");
		System.out.println("Nama\t: Nopita");
		System.out.println("Nim\t: Nim pembuat");
		System.out.println("Kelas\t: A/B/C pembuat");
		System.out.print("\n--- 1. Menyimpan data pada Array ---");
		System.out.print("\n--- 2. Mengurutkan data pada Array yang sudah diasukan dari kecil ke besar ---");
		System.out.println("\n--- 3. Pencarian data pada Array yang sudah diasukan ---");

		simpanlDataNopita();
		tampilDataNopita();
		
	}
	
	///======================== Akhir kode program Milik Nopita ======================== 

}
