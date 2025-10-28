// Estado Novo (Concrete State 1)
public class NovoEstado implements PedidoEstado {

    private static final NovoEstado instance = new NovoEstado();

    private NovoEstado() {}

    public static NovoEstado getInstance() {
        return instance;
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("Pedido pago com sucesso.");
        // Transição de estado: Novo -> Pago
        pedido.setEstado(PagoEstado.getInstance());
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: Não é possível enviar um pedido que não foi pago.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: Não é possível entregar um pedido que não foi pago.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido cancelado.");
        // Transição de estado: Novo -> Cancelado
        pedido.setEstado(CancelandoEstado.getInstance());
    }

    @Override
    public String getNome() {
        return "Novo";
    }
}