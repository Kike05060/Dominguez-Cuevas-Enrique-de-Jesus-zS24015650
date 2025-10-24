import java.util.Scanner;
public class Ej04 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el año de tu nacimiento");
        int año = sc.nextInt();
        System.out.println("Dime el año actual");
        int actual = sc.nextInt();
        int edad = actual - año;
        System.out.println("Tu edad es:" + edad);
        sc.close();
    }
}