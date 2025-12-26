 import java.util.Scanner;
 public class rektor{
    public static void main(String[] args){
        Integer r = 1;
        Scanner input = new Scanner(System.in);
        System.out.print("N = ");
        Integer N = input.nextInt();
        Integer c = N ; 
        do {
            r = r + N ; 
            c--;
        }while(c >= 1 );
        System.out.println("faktorial" + N + "="+ r);
    }
}



