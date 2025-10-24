import java.util.Scanner;
public class Ej03{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime tu edad");
        int edad = sc.nextInt();
        int pulsaciones = ((220 - edad) /10);
        System.out.println(" Tus pulsaciones son:" + pulsaciones);
        sc. close();
    }
}