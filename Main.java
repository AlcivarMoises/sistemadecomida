import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Pedido> pedidos = new ArrayList<>();

        // Crear pedidos
        pedidos.add(new PedidoPizza(
                "Moises", "Tolita", 120.0, true,
                "Delgada", new String[]{"Queso", "Jamon", "Tomate"}
        ));

        pedidos.add(new PedidoHamburguesa(
                "Javier", "La y", 90.0, false,
                "Res", true
        ));

        pedidos.add(new PedidoPizza(
                "Jmailth", "Palmas", 150.0, true,
                "Gruesa", new String[]{"Pepperoni", "Queso"}
        ));

        pedidos.add(new PedidoHamburguesa(
                "Elian", "Codesa", 80.0, true,
                "Pollo", false
        ));

        // ========================
        //   PROCESAMIENTO COMPLETO
        // ========================
        System.out.println("===== PROCESANDO PEDIDOS =====\n");

        for (Pedido pedido : pedidos) {

            System.out.println("Cliente: " + pedido.getCliente());
            System.out.println("Tipo Pedido: " + pedido.getTipo());
            System.out.println("Delivery: " + (pedido.isDelivery() ? "Sí" : "No"));
            System.out.println("Dirección: " + pedido.getDireccion());
            System.out.println();

            // Métodos polimórficos
            pedido.mostrarDetallesEspeciales();
            pedido.mostrarResumenPedido();

            System.out.println("Costo Total: $" + pedido.calcularCostoTotal());
            System.out.println("Tiempo Estimado: " + pedido.estimarTiempoEntrega() + " min");
            System.out.println("-----------------------------------------------------\n");
        }

        // ========================
        //   REPORTE FINAL
        // ========================
        System.out.println("=========== REPORTE GENERAL DE CLIENTES ===========");

        for (Pedido pedido : pedidos) {
            System.out.println(
                    "Cliente: " + pedido.getCliente() +
                            " | Tipo: " + pedido.getTipo() +
                            " | Delivery: " + (pedido.isDelivery() ? "Sí" : "No") +
                            " | Total: $" + pedido.calcularCostoTotal()
            );
        }
    }
}
