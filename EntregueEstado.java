// Estado Entregue (Concrete State 4 - Terminal)
public class EntregueEstado implements PedidoEstado {

    private static final EntregueEstado instance = new EntregueEstado();

    private EntregueEstado() {}

    public static EntregueEstado getInstance() {
        return instance;
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("ERRO: O pedido já foi entregue.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: O pedido já foi entregue.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: O pedido já foi entregue.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("ERRO: Não é possível cancelar um pedido que já foi entregue.");
    }
    
    @Override
    public String getNome() {
        return "Entregue";
    }
}