// Estado Pago (Concrete State 2)
public class PagoEstado implements PedidoEstado {

    private static final PagoEstado instance = new PagoEstado();

    private PagoEstado() {}

    public static PagoEstado getInstance() {
        return instance;
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("ERRO: O pedido já está pago.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("Pedido enviado para o cliente.");
        // Transição de estado: Pago -> Enviado
        pedido.setEstado(EnviandoEstado.getInstance());
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: O pedido ainda não foi enviado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("Pedido (pago) cancelado. Iniciando reembolso.");
        // Transição de estado: Pago -> Cancelado
        pedido.setEstado(CancelandoEstado.getInstance());
    }
    
    @Override
    public String getNome() {
        return "Pago";
    }
}