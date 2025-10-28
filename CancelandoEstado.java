// Estado Cancelado (Concrete State 5 - Terminal)
public class CancelandoEstado implements PedidoEstado {

    private static final CancelandoEstado instance = new CancelandoEstado();

    private CancelandoEstado() {}

    public static CancelandoEstado getInstance() {
        return instance;
    }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("ERRO: O pedido está cancelado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("ERRO: O pedido está cancelado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        System.out.println("ERRO: O pedido está cancelado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("ERRO: O pedido já está cancelado.");
    }
    
    @Override
    public String getNome() {
        return "Cancelado";
    }
}
