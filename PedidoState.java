public interface PedidoState {
    void pagar(Pedido order);
    void enviar(Pedido order);
    void entregar(Pedido order);
    void cancelar(Pedido order);

    String getNomeEstado();
}
