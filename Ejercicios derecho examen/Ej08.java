import java.util.Scanner;
public class Ej08 {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Cuanto dinero deseas invertir");
	double dinero = sc.nextDouble();
	double Resultado = (dinero * 0.02);
	System.out.println("En un mes obtendrías:" + Resultado);
	sc.close();
	}
}
  