public class EstadoPago implements PedidoState {

    @Override
    public void pagar(Pedido order) {
        System.out.println("[ERRO] Pedido já está pago.");
    }

    @Override
    public void enviar(Pedido order) {
        System.out.println("[OK] Pedido enviado ao cliente.");
        order.setEstadoAtual(new EstadoEnviado());
    }

    @Override
    public void entregar(Pedido order) {
        System.out.println("[ERRO] Não é possível marcar como entregue antes de enviar.");
    }

    @Override
    public void cancelar(Pedido order) {
        System.out.println("[OK] Pedido cancelado e pagamento estornado.");
        order.setEstadoAtual(new EstadoCancelado());
    }

    @Override
    public String getNomeEstado() {
        return "Pago";
    }
}
