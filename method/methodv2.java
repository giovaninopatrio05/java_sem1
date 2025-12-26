 public class methodv2{
    public static void salamdatang(){
        System.out.println("selamat datang di java!");
    }
    public static int kali(int a, int b){
        return a * b;
    }
    public static double bagi(double a , double b) {
        return a/b ;
    }
    public static void main(String[] args){
        salamdatang();

        int hasil = kali (4,6);
        System.out.println("hasil kali =" + hasil);
        double hasilbagi = bagi (7,8);
        System.out.println("hasil bagi = " + hasilbagi);
    }
 }