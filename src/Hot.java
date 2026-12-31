import constant.Base;

public class Hot extends Temperature {
    @Override
    public void prepare(Base base) {
        if (base == Base.WATER)
            System.out.println("약 90도의 따뜻한 물을 준비합니다.");
        else doSteam(base);
    }

    public void doSteam(Base base) {
        System.out.println("피쳐에 담긴 " + base + " 베이스를 약 65~70도로 거품층을 내며 스티밍을 합니다.");
    }
}
