import java.util.Scanner;
public class Ej06 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("NO de alumnos:");
    int NO = sc.nextInt();
    System.out.println("Cuantos son hombres");
    int hombres = sc.nextInt();
    double Porcentaje = (hombres * 100.0)/NO;
    System.out.println("El porcentaje de Hombres es:" + Porcentaje + "%");
    sc.close();
    }
}