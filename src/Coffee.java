import constant.Base;
import constant.Bean;
import constant.Ingredient;
import constant.OrderType;

public class Coffee extends Beverage{
    public Bean bean;

    public Coffee(String name, int price, OrderType orderType, Temperature temperature, Base base, Ingredient ingredient, Bean bean) {
        super(name, price, orderType, temperature, base, ingredient);
        this.bean = bean;
    }

    @Override
    public void complete() {
        super.complete();
    }

    public void extract() {

    }

    public void doLatteArt() {

    }
}
