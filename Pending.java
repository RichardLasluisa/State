package state.src

public class Pending implements OrderState {

    @Override
    public void pay(Order order) {
        System.out.println("Pago recibido. Cambiando a PAID.");
        order.changeState(new Paid());
    }

    @Override
    public void ship(Order order) {
        throw new IllegalStateException("No se puede enviar: el pedido está PENDING.");
    }
    
    @Override
    public void cancelado(Order order) {
    	System.out.println("Instrucción recibido. Cambiando a Cancelado.");
        order.changeState(new Cancelado());

    }

}
