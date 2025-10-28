// Classe Pedido (Context)
public class Pedido {

    // O estado atual do pedido
    private PedidoEstado estado;

    public Pedido() {
        // O estado inicial de todo pedido é "Novo"
        // Usamos o padrão Singleton para os estados, pois eles não têm dados próprios
        this.estado = NovoEstado.getInstance();
    }

    // Método para transitar para um novo estado
    public void setEstado(PedidoEstado estado) {
        this.estado = estado;
    }

    // Métodos de ação que delegam o comportamento para o estado atual
    public void pagar() {
        estado.pagar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }
    
    public void printStatus() {
        System.out.println("STATUS ATUAL: " + estado.getNome());
    }
}