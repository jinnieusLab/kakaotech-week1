package constant;

public enum BeverageMenu {
    // 커피
    AMERICANO("아메리카노", 4000, Base.WATER, Ingredient.NONE, true),
    LATTE("라떼", 4500, Base.MILK, Ingredient.NONE, true),
    VANILLA_LATTE("바닐라라떼", 5000, Base.MILK, Ingredient.SYRUP, true),
    TEXTURE_LATTE("텍스처라떼", 5000, Base.MILK, Ingredient.SUGAR, true),

    // 논커피
    VELVET_BERRY_CHOCO("벨벳베리", 5500, Base.MILK, Ingredient.STRAWBERRY, false),
    COCOA("코코아", 5000, Base.MILK, Ingredient.CHOCO, false),
    MATCHA_MILK("우지말차밀크", 5500, Base.MILK, Ingredient.MATCHA, false),
    MILK_TEA("밀크티", 5000, Base.MILKTEA, Ingredient.SYRUP, false);

    public final String name;
    public final int price;
    public final Base base;
    public final Ingredient ingredient;
    public final boolean isCoffee;

    BeverageMenu(String name, int price, Base base, Ingredient ingredient, boolean isCoffee) {
        this.name = name;
        this.price = price;
        this.base = base;
        this.ingredient = ingredient;
        this.isCoffee = isCoffee;
    }
}
