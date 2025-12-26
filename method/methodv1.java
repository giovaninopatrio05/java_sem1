 public class methodv1{
    public static void salamdatang(){
        System.out.println("selamat datang di java!");
    }
    public static int tambah(int a, int b){
        return a + b;
    }
    public static double luaslingkaran(double r) {
        return 3.14 * r * r ;
    }
    public static void main(String[] args){
        salamdatang();

        int hasil = tambah (4,6);
        System.out.println("hasil tambah =" + hasil);

        System.out.println("luas lingkaran = " + luaslingkaran(7));
    }
 }