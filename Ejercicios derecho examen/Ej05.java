import java.util.Scanner;
public class Ej05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame los grados C");
        double C = sc.nextDouble();
        double F = ((C + 9/5) + 32);
        double A = (C + 273.15);
        System.out.println("Tus grados celcius son:" + F);
        System.out.println("Tus grados Celsius en absolutos son "+ A);
        sc.close();
    }
}