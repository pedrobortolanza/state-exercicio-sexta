public class EstadoEnviado implements PedidoState {

    @Override
    public void pagar(Pedido order) {
        System.out.println("[ERRO] Pedido já foi pago.");
    }

    @Override
    public void enviar(Pedido order) {
        System.out.println("[ERRO] Pedido já foi enviado.");
    }

    @Override
    public void entregar(Pedido order) {
        System.out.println("[OK] Cliente confirmou o recebimento.");
        order.setEstadoAtual(new EstadoEntregue());
    }

    @Override
    public void cancelar(Pedido order) {
        System.out.println("[ERRO] Não é possível cancelar. Pedido já saiu para entrega.");
    }

    @Override
    public String getNomeEstado() {
        return "Enviado";
    }
}
