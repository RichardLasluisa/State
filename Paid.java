package state.src

public class Paid implements OrderState {

    @Override
    public void pay(Order ctx) {
        throw new IllegalStateException("Ya está pagado.");
    }

    @Override
    public void ship(Order ctx) {
        System.out.println("Enviando pedido. Cambiando a SHIPPED.");
        ctx.changeState(new Shipped());
    }
    
    @Override
    public void cancelado(Order ctx) {
        System.out.println("Enviando pedido. Se lo cancelará");
        ctx.changeState(new Cancelado());
    }

}
