import constant.Base;
import constant.Ingredient;
import constant.OrderType;

public class Beverage extends Product {
    public Temperature temperature;
    public Base base;
    public Ingredient ingredient;

    @Override
    public void give(String name, OrderType orderType) {
        // TODO
        System.out.println();
    }

    public void prepareCup() {
        System.out.println();
    }

    public void pourBase(Base base) {
        System.out.println();
    }

    public void putIngredient(Ingredient ingredient) {
        System.out.println();
    }

    public void complete() {
        System.out.println();
    }
}
