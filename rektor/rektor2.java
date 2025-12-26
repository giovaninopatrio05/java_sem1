import java.util.Scanner;
public class rektor2{
    public static void main(String[] args) {
        int r = 1;
        Scanner input = new Scanner(System.in);
        System.out.print("N = ");
        int N = input.nextInt();

        int c = N;

        do {
            r = r * c;
            c--;
        } while(c >= 1);

        System.out.println("Faktorial " + N + " = " + r);
    }
}