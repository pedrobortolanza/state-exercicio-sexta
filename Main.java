public class Main {
    public static void main(String[] args) {

        System.out.println("=== PEDIDO A ===");
        Pedido pedidoA = new Pedido();
        System.out.println("Estado inicial: " + pedidoA.getEstado());

        pedidoA.pagar();
        System.out.println("Estado agora: " + pedidoA.getEstado());

        pedidoA.enviar();
        System.out.println("Estado agora: " + pedidoA.getEstado());

        pedidoA.entregar();
        System.out.println("Estado final: " + pedidoA.getEstado());

        // Tentando fazer algo depois que já entregou
        pedidoA.cancelar();
        pedidoA.enviar();

        System.out.println("\n=== PEDIDO B ===");
        Pedido pedidoB = new Pedido();
        System.out.println("Estado inicial: " + pedidoB.getEstado());

        pedidoB.cancelar();
        System.out.println("Estado agora: " + pedidoB.getEstado());

        // Tentando pagar depois de cancelado
        pedidoB.pagar();
    }
}
