import java.util.Scanner;
public class Ej01 {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
         System.out.print(" ingresa la cantidad ");
    double metros = sc.nextDouble();
    double pies = metros * 3.28084;
    double pulgadas = metros * 39.3701;
        System.out.println(metros + " metros equivalen a:");
        System.out.println(pies + " pies");
        System.out.println(pulgadas + " pulgadas");

        sc.close();
    }
}