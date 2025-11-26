import java.util.Scanner;

public class Facturacion {

    //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
        public static void main(String[] args) {
            //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
            // to see how IntelliJ IDEA suggests fixing it.
            String nombreProducto;
            double precioProdcuto;
            int cantidadAcomprar;
            final double impuesto = 0.21;
            double dineroCliente;

            Scanner scanner = new Scanner(System.in);

            System.out.println("Ingresa el nombre del prodcuto: ");
            nombreProducto = scanner.nextLine();

            System.out.println("Ingresa el precio del prodcuto: ");
            precioProdcuto = scanner.nextDouble();

            scanner.nextLine();

            System.out.println("Ingresa la cantidad que vas a comprar: ");
            cantidadAcomprar = scanner.nextInt();

            scanner.nextLine();

            System.out.println("Ingresa cuanto dinero traes: ");
            dineroCliente = scanner.nextDouble();

            scanner.nextLine();

            scanner.close();

            double subtotal = precioProdcuto * cantidadAcomprar;

            double valorImpuesto = subtotal * impuesto;

            double totalApagar = subtotal + valorImpuesto;
            int totalRedondeado = (int) totalApagar;

            boolean puedeComprar = dineroCliente >= totalApagar;

            System.out.println("producto: "+ nombreProducto);
            System.out.println("precio: " + precioProdcuto);
            System.out.println("cantidad: "+ cantidadAcomprar);
            System.out.println("subtotal: "+ subtotal);
            System.out.println("IVA: " + valorImpuesto);
            System.out.println("total: "+ totalApagar);
            System.out.println("Total con la promoción No Centavo: "+ totalRedondeado);
            System.out.println("¿Compra aprobada?: "+ puedeComprar);
        }
    }

