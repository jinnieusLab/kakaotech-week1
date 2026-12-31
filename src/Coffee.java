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
        startMaking();

        prepareCup();
        extract();
        putIngredient(ingredient);

        temperature.prepare(base);

        if(temperature instanceof Hot && base == Base.MILK)
            doLatteArt();
        else pourBase(base);

        System.out.println("음료를 완성했습니다.");

        give();
    }

    public void extract() {
        System.out.println(bean + " 원두로 샷을 추출한 후 잔에 넣습니다.");
    }

    public void doLatteArt() {
        System.out.println("라떼아트로 하트 모양을 그립니다.");
    }
}
