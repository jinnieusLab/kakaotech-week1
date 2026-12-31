import constant.Base;

public class Iced extends Temperature {
    @Override
    public void prepare(Base base) {
        System.out.println(base +" 베이스를 냉장고에서 꺼냅니다.");
        putIce();
    }

    public void putIce() {
        System.out.println("컵에 얼음을 담습니다.");
    }
}
