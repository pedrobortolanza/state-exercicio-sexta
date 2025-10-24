public class EstadoEntregue implements PedidoState {

    @Override
    public void pagar(Pedido order) {
        System.out.println("[ERRO] Pedido já foi concluído e entregue.");
    }

    @Override
    public void enviar(Pedido order) {
        System.out.println("[ERRO] Pedido já foi entregue.");
    }

    @Override
    public void entregar(Pedido order) {
        System.out.println("[ERRO] Pedido já está marcado como entregue.");
    }

    @Override
    public void cancelar(Pedido order) {
        System.out.println("[ERRO] Não é possível cancelar um pedido que já foi entregue.");
    }

    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
}
