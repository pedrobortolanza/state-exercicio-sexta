public class EstadoNovo implements PedidoState {

    @Override
    public void pagar(Pedido order) {
        System.out.println("[OK] Pagamento registrado. Pedido agora está PAGO.");
        order.setEstadoAtual(new EstadoPago());
    }

    @Override
    public void enviar(Pedido order) {
        System.out.println("[ERRO] Não é possível enviar um pedido que ainda não foi pago.");
    }

    @Override
    public void entregar(Pedido order) {
        System.out.println("[ERRO] Não é possível entregar um pedido que nem foi enviado.");
    }

    @Override
    public void cancelar(Pedido order) {
        System.out.println("[OK] Pedido cancelado antes do pagamento.");
        order.setEstadoAtual(new EstadoCancelado());
    }

    @Override
    public String getNomeEstado() {
        return "Novo";
    }
}
