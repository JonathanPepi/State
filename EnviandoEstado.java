// Estado Enviado (Concrete State 3)
public class EnviandoEstado implements PedidoEstado {

    private static final EnviandoEstado instance = new EnviandoEstado();

    private EnviandoEstado() {}

    public static EnviandoEstado getInstance() {
        return instance;
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("ERRO: O pedido já está pago e foi enviado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: O pedido já foi enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("Pedido entregue ao cliente.");
        // Transição de estado: Enviado -> Entregue
        pedido.setEstado(EntregueEstado.getInstance());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("ERRO: Não é possível cancelar um pedido que já foi enviado.");
    }
    
    @Override
    public String getNome() {
        return "Enviado";
    }
}
