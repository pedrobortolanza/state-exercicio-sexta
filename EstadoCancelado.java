public class EstadoCancelado implements PedidoState {

    @Override
    public void pagar(Pedido order) {
        System.out.println("[ERRO] Pedido cancelado. Não é possível pagar.");
    }

    @Override
    public void enviar(Pedido order) {
        System.out.println("[ERRO] Pedido cancelado. Não é possível enviar.");
    }

    @Override
    public void entregar(Pedido order) {
        System.out.println("[ERRO] Pedido cancelado. Não é possível entregar.");
    }

    @Override
    public void cancelar(Pedido order) {
        System.out.println("[ERRO] Pedido já está cancelado.");
    }

    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
}
