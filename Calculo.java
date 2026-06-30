import java.util.Scanner;

public class Calculo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Ingrese nombre del trabajador: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese horas trabajadas: ");
        double horas = sc.nextDouble();

        System.out.print("Ingrese pago por hora: ");
        double pagoHora = sc.nextDouble();

        System.out.print("Ingrese minutos de tardanza: ");
        double tardanza = sc.nextDouble();


        double sueldoBruto = horas * pagoHora;


        double descuentoAFP = sueldoBruto * 0.10;


        double descuentoTardanza = sueldoBruto * 0.0005 * tardanza;


        double sueldoNeto = sueldoBruto - descuentoAFP - descuentoTardanza;


        System.out.println("\n RESULTADO ");
        System.out.println("Trabajador: " + nombre);
        System.out.println("Sueldo Bruto: S/ " + sueldoBruto);
        System.out.println("Descuento AFP: S/ " + descuentoAFP);
        System.out.println("Descuento por tardanza: S/ " + descuentoTardanza);
        System.out.println("Sueldo Neto: S/ " + sueldoNeto);

        sc.close();
    }
}

	
	


        		 