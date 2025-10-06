package state.src

public interface OrderState {
    void pay(Order ctx);
    void ship(Order ctx);
    void cancelado(Order ctx);
  
}
