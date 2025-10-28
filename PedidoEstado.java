// Interface PedidoEstado (State)
public interface PedidoEstado {
    
    // Métodos para todas as ações possíveis
    void pagar(Pedido pedido);
    void enviar(Pedido pedido);
    void entregar(Pedido pedido);
    void cancelar(Pedido pedido);
    
    // Um método auxiliar para saber o nome do estado
    String getNome();
}