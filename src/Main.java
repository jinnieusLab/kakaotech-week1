import constant.Bean;
import constant.BeverageMenu;
import constant.OrderType;

import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static OrderType orderType;

    public static void main(String[] args) {
        System.out.println("-------------------\n" +
                "어서오세요 카페 구름입니다. 주문을 도와드릴까요?");
        orderType = chooseOrderType();
        if (orderType == null) {
            System.out.println("주문을 종료합니다.");
            return;
        }

        Financier financier = orderFinancier();
        Beverage beverage = orderBeverage();
        if (financier == null && beverage == null) {
            System.out.println("주문하신 상품이 없습니다.");
            return;
        }

        pay(financier, beverage);

        if (beverage != null) {
            beverage.complete();
        }
        if (financier != null) {
            financier.give();
        }
    }

    // 주문 타입 선택
    static OrderType chooseOrderType() {
        System.out.print("----------\n" +
                "1. 매장\n" +
                "2. 포장\n" +
                "3. 배달\n" +
                "어떻게 이용하시겠습니까? (주문하지 않을 시 0번): ");

        int num = sc.nextInt();

        while (num < 0 || num > 3) {
            System.out.print("0번부터 3번 사이의 번호를 입력해주세요: ");
            num = sc.nextInt();
        }

        if (num == 1) {
            return OrderType.HERE;
        } else if (num == 2) {
            return OrderType.TOGO;
        } else if (num == 3) {
            return OrderType.DELIVERY;
        }
        return null;
    }

    // 휘낭시에 주문
    static Financier orderFinancier() {
        String[] financierList = {"플레인", "고흥 유자", "제주 말차", "흑임자 인절미", "라즈베리 피스타치오",
                "딥 모카", "얼그레이", "시나몬 크럼블", "솔티드 쇼콜라", "토피 캐러멜" };

        System.out.print("----------\n" +
                "휘낭시에(3,000원)\n");

        for (int i=1; i<=financierList.length; i++) {
            System.out.println(i + ". " + financierList[i-1]);
        }

        System.out.print("\n주문할 휘낭시에의 번호를 입력해주세요. (주문하지 않을 시 0번): ");

        int finNum = sc.nextInt();

        while (finNum < 0 || finNum > financierList.length) {
            System.out.print("0번부터 " + financierList.length + "번 사이의 번호를 입력해주세요: ");
            finNum = sc.nextInt();
            System.out.println();
        }
        if (finNum == 0) {
            return null;
        }

        return new Financier(financierList[finNum-1], 3000, orderType);
    }

    // 음료 주문
    static Beverage orderBeverage() {
        BeverageMenu[] menuList = BeverageMenu.values();

        System.out.print("\n----------\n" +
                "음료\n");

        for (int i=1; i<=menuList.length; i++) {
            BeverageMenu menu = menuList[i-1];

            // 커피/논커피가 바뀔 때 제목 출력
            if (i == 1 || menu.isCoffee != menuList[i-2].isCoffee) {
                System.out.println(menu.isCoffee ? "\n[커피]" : "\n[논커피]");
            }

            System.out.println(i + ". " + menu.name + " (" + menu.price + "원)");
        }

        System.out.print("\n주문할 음료의 번호를 입력해주세요. (주문하지 않을 시 0번): ");

        int bevNum = sc.nextInt();

        while (bevNum < 0 || bevNum > menuList.length) {
            System.out.println("0번부터 " + menuList.length + "번 사이의 번호를 입력해주세요: ");
            bevNum = sc.nextInt();
        }
        if (bevNum == 0) {
            return null;
        }

        BeverageMenu menu = menuList[bevNum-1];
        Temperature temperature = chooseTemperature();

        if (menu.isCoffee) {
            return new Coffee(menu.name, menu.price, orderType, temperature, menu.base, menu.ingredient, chooseBean());
        }
        return new NonCoffee(menu.name, menu.price, orderType, temperature, menu.base, menu.ingredient);
    }

    // 온도 선택
    static Temperature chooseTemperature() {
        while (true) {
            System.out.print("----------\n" +
                    "1. 핫\n" +
                    "2. 아이스\n" +
                    "온도를 선택해주세요: ");

            int num = sc.nextInt();
            if (num == 1) {
                return new Hot();
            } else if (num == 2) {
                return new Iced();
            }
            System.out.println("1번 또는 2번을 입력해주세요.");
        }
    }

    // 원두 선택
    static Bean chooseBean() {
        while (true) {
            System.out.print("----------\n" +
                    "1. 카페인\n" +
                    "2. 디카페인\n" +
                    "원두를 선택해주세요: ");

            int num = sc.nextInt();
            if (num == 1) {
                return Bean.CAFFEINE;
            } else if (num == 2) {
                return Bean.DECAF;
            }
            System.out.println("1번 또는 2번을 입력해주세요.");
        }
    }

    // 결제
    static void pay(Financier financier, Beverage beverage) {
        int totalPrice = 0;
        if (financier != null) {
            totalPrice += financier.price;
        }
        if (beverage != null) {
            totalPrice += beverage.price;
        }

        System.out.println("\n--------\n결제\n" +
                 totalPrice + "원을 결제합니다.");
    }
}
