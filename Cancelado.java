package state.src;

public class cancelado implements OrderState {
    @Override
    public void pay(Order ctx) {
        throw new IllegalStateException("Ya está pagado.");
    }

    @Override
    public void ship(Order ctx) {
        throw new IllegalStateException("Ya está enviado.");
    }
          
	@Override
    public void cancel(Order ctx) {
        System.out.println("Cancelando pedido. Cambiando a Cancelado.");
        ctx.changeState(new Cancelado());
    }	

}