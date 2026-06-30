import java.util.ArrayList;
import java.util.Scanner;

class Producto {
    String nombre;
    double precio;
    int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return precio * cantidad;
    }
}

public class GestiondeVentas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Producto> lista = new ArrayList<>();

        String continuar;

        do {
            System.out.print("Nombre del producto: ");
            String nombre = sc.nextLine();

            System.out.print("Precio: ");
            double precio = sc.nextDouble();

            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();
            sc.nextLine(); 

            lista.add(new Producto(nombre, precio, cantidad));

            System.out.print("¿Desea agregar otro producto? (s/n): ");
            continuar = sc.nextLine();

        } while (continuar.equalsIgnoreCase("s"));

        double totalCompra = 0;
        Producto productoMasCaro = lista.get(0);
        Producto mayorCantidad = lista.get(0);

        System.out.println("\n DETALLE DE PRODUCTOS ");

        for (Producto p : lista) {
            double subtotal = p.getSubtotal();
            totalCompra += subtotal;

            System.out.println("Producto: " + p.nombre +
                    " | Subtotal: S/ " + subtotal);

            if (p.precio > productoMasCaro.precio) {
                productoMasCaro = p;
            }

            if (p.cantidad > mayorCantidad.cantidad) {
                mayorCantidad = p;
            }
        }

        double igv = totalCompra * 0.18;
        double totalPagar = totalCompra + igv;

        System.out.println("\n RESUMEN ");
        System.out.println("Total de productos: " + lista.size());
        System.out.println("Total de compra: S/ " + totalCompra);
        System.out.println("IGV (18%): S/ " + igv);
        System.out.println("Total a pagar: S/ " + totalPagar);
        System.out.println("Producto más caro: " + productoMasCaro.nombre);
        System.out.println("Producto con mayor cantidad: " + mayorCantidad.nombre);

        sc.close();
    }
}
