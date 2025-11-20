import java.util.Scanner;

public class sistema_registro {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Limite de productos: ");
        int limite = sc.nextInt();

        int contador = 0;

        while (contador < limite) {

            System.out.println("Producto #" + (contador + 1));
            System.out.println("Nombre: ");
            String nombre = sc.next();

            System.out.println("Precio base: ");
            double precio = sc.nextDouble();

            System.out.print("¿Tiene IVA? (1 = sí, 0 = no): ");
            int tieneIVA = sc.nextInt();

            // Calculos
            double imc = precio * 0.015;               // 1.5%
            double iva = (tieneIVA == 1) ? precio * 0.13 : 0;
            double total = precio + imc + iva;

            // Resultados
            System.out.println("IMC: " + imc);
            System.out.println("IVA: " + iva);
            System.out.println("Precio Final: " + total);

            contador++;
        }

        System.out.println("\nRegistro completado.");
    }
}
