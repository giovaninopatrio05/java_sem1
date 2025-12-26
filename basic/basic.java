public class basic{
    public static void main(String[] args){
        int umur = 19 ;
        String nama ="giovani";
        double berat = 55.5;
        char kelas = 'b';
        String prodi = "ilkom";

        System.out.println(" nama : " +  nama);
        System.out.println(" umur : " +  umur);
        System.out.println(" berat : " + berat);
        System.out.println(" kelas : " + kelas);
        System.out.println(" prodi : " + prodi);

        int j = 1; 
        while ( j <= 5 ){
            System.out.println("while ke" + j);
            j++;
        }
        while ( j >= 1 ){
            System.out.println("while turun ke " + j);
            j--;
        }
        int k = 1;
        do {
            System.out.println("do while ke " + k);
            k++;
        }while(k <= 10) ;
    }
}