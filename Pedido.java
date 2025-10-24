public class Pedido {
    private PedidoState estadoAtual;

    public Pedido() {
        this.estadoAtual = new EstadoNovo(); // Estado inicial
    }

    protected void setEstadoAtual(PedidoState novoEstado) {
        this.estadoAtual = novoEstado;
    }
    public String getEstado() {
        return estadoAtual.getNomeEstado();
    }
    public void pagar() {
        estadoAtual.pagar(this);
    }

    public void enviar() {
        estadoAtual.enviar(this);
    }

    public void entregar() {
        estadoAtual.entregar(this);
    }

    public void cancelar() {
        estadoAtual.cancelar(this);
    }
}
