import constant.Base;
import constant.Ingredient;
import constant.OrderType;

public class NonCoffee extends Beverage {
    public NonCoffee(String name, int price, OrderType orderType, Temperature temperature, Base base, Ingredient ingredient) {
        super(name, price, orderType, temperature, base, ingredient);
    }

    @Override
    public void complete() {
        super.complete();
    }
}
