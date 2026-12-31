import constant.OrderType;

public class Financier extends Product {

    @Override
    public void give(String name, OrderType orderType) {
        if (orderType == OrderType.HERE)
            System.out.println(name + " 1개를 접시에 담아 서빙합니다.");
        else if (orderType == OrderType.TOGO) {
            System.out.println(name + " 1개를 실링지에 포장하여 고객에게 전달합니다.");
        }
        else {
            System.out.println(name + " 1개를 실링지에 포장하여 라이더에게 전달합니다.");
        }
    }
}
