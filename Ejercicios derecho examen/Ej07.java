import java.util.Scanner;
public class Ej07 {
	public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	System.out.println("Cual es tu total:");
	double total = sc.nextDouble();
	double descuento = (total * 0.15);
	double resultado = (descuento - total);
	System.out.println("Su total C/Desc es de:" + resultado);
	sc.close();
	}
}