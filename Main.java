public class Main {
    public static void main(String[] args) {
        System.out.println("--- Pedido 1 (Fluxo Feliz) ---");
        Pedido pedido1 = new Pedido();
        pedido1.printStatus(); // Novo

        pedido1.enviar();      // Erro
        pedido1.pagar();       // OK
        pedido1.printStatus(); // Pago

        pedido1.pagar();       // Erro
        pedido1.enviar();      // OK
        pedido1.printStatus(); // Enviado

        pedido1.cancelar();    // Erro
        pedido1.entregar();    // OK
        pedido1.printStatus(); // Entregue

        pedido1.pagar();       // Erro

        System.out.println("\n--- Pedido 2 (Fluxo com Cancelamento) ---");
        Pedido pedido2 = new Pedido();
        pedido2.printStatus(); // Novo
        
        pedido2.cancelar();    // OK
        pedido2.printStatus(); // Cancelado
        
        pedido2.pagar();       // Erro
        pedido2.enviar();      // Erro
    }
}