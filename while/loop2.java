public class loop2{
    public static void main(String[] args){
        // naik
        int k = 1; 
        do { 
            System.out.println("do while ke" + k);
            k++;
        } while (k <= 5);
        // turun
        do { 
            System.out.println("do while ke" + k );
            k--;
        } while (k >= 1);
    }
}