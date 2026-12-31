import constant.Base;
import constant.Ingredient;
import constant.OrderType;

public class Beverage extends Product {
    public Temperature temperature;
    public Base base;
    public Ingredient ingredient;

    public Beverage(String name, int price, OrderType orderType, Temperature temperature, Base base, Ingredient ingredient) {
        super(name, price, orderType);
        this.temperature = temperature;
        this.base = base;
        this.ingredient = ingredient;
    }

    @Override
    public void give() {
        if (orderType == OrderType.HERE)
            System.out.println(name + " 1개를 머그컵에 담아 서빙합니다.");
        else if (orderType == OrderType.TOGO) {
            System.out.println(name + " 1개를 일회용 컵에 담아 고객에게 전달합니다.");
        }
        else {
            System.out.println(name + " 1개를 일회용 컵에 담고, 실링하여 라이더에게 전달합니다.");
        }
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
