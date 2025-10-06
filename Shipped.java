package state.src;

public class Shipped implements OrderState {

	@Override
	public void pay(Order ctx) {
        throw new IllegalStateException("Ya fue pagada.");
    }

    @Override
    public void ship(Order ctx) {
        System.out.println("Ya está SHIPPED.");
    }
    
    @Override
    public void cancelado(Order ctx) {
        System.out.println("Instrucción recibido. Cambiando a Cancelado.");
        order.changeState(new Cancelado());

    }
}