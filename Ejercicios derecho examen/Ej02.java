import java.util.Scanner;
public class Ej02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dame el radio de la figura");
        double radio = sc.nextDouble();
         double circunferencia = 2 * 3.1416 * radio;
        System.out.println(" la circunferencia:" + circunferencia);
        sc.close();
    }
}