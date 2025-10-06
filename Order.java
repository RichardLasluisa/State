package state.src

public class Order {
    
    private OrderState state = new Shipped();
    
    public void pay()  { 
        state.pay(this); 
    }
    
    public void ship() { 
        state.ship(this); 
    }
    
    public void cancelado() { 
        state.cancel(this); 
    }
    
    void changeState(OrderState s) {
        this.state = s; 
    }

}