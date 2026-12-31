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
        if (orderType == OrderType.HERE) {
            System.out.println(name + " 1잔을 자리로 서빙합니다.");
        } else if (orderType == OrderType.TOGO) {
            System.out.println(name + " 1잔을 고객에게 전달합니다.");
        } else {
            System.out.println(name + " 1잔을 실링하여 라이더에게 전달합니다.");
        }
    }

    public void startMaking() {
        System.out.println("\n********\n" +
                "스태프 존으로 이동 중...\n" +
                ".\n" +
                ".\n" +
                ".\n" +
                "이제 주문서에 따라 음료를 제조합시다.");
    }

    public void prepareCup() {
        if (orderType == OrderType.HERE) {
            System.out.println("머그컵 1잔을 꺼냅니다.");
        } else {
            System.out.println("일회용 컵 1잔을 꺼냅니다.");
        }
    }

    public void pourBase(Base base) {
        System.out.println(base + " 베이스를 붓습니다.");
    }

    public void putIngredient(Ingredient ingredient) {
        if (ingredient == Ingredient.NONE){
            return;
        }

        System.out.println(ingredient + " 재료를 넣습니다.");
    }

    public void complete() {
        startMaking();

        prepareCup();
        temperature.prepare(base);
        pourBase(base);
        putIngredient(ingredient);

        System.out.println("음료를 완성했습니다.");

        give();
    }
}
