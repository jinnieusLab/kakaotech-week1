import constant.OrderType;

public class Product {
    public String name;
    public int price;
    public OrderType orderType;

    public Product(String name, int price, OrderType orderType) {
        this.name = name;
        this.price = price;
        this.orderType = orderType;
    }

    public void give() {
        System.out.println(name + " " + orderType+" 주문을 완료하여 전달합니다.\n" +
                "---" + price + "원 결제 완료---");
    }
}
