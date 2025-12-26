import java.util.Scanner;
public class skenerv1{
    public static void main(String[] args){
        // membuat objek scanner untuk membaca input dari keyboard
        Scanner input = new Scanner(System.in);

        System.out.println("PROGRAM INPUT DATA DARI KEYBOARD");

        System.out.print("masukan nama anda :" );
        String nama = input.nextLine();

        System.out.print("masukan umur anda : ");
        int umur = input.nextInt();

        System.out.print("masukan tinggi badan anda : (dalam cm) : ");
        float tinggi = input.nextFloat();

        System.out.println("hasil input");
        System.out.println("nama : " + nama);
        System.out.println("umur : " + umur + "tahun");
        System.out.println("tinggi : " + tinggi + "cm");

        input.close();
    }
}