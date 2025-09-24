package BuilderPattern;

public class MealBuilder {

    private String mainDish;
    private String sideDish;
    private String drink;
    private String dessert;
    private String appetizer;

public MealBuilder(String mainDish,String sideDish, String drink){

    this.mainDish = mainDish;
    this.sideDish = sideDish;
    this.drink = drink;
}
    public MealBuilder setDessert(String dessert) {
        this.dessert = dessert;
        return this;
    }

    public MealBuilder setAppetizer(String appetizer) {
        this.appetizer = appetizer;
        return this;
    }

    public Meal build() {
        return Meal.getInstance(this);
    }

    public String getMainDish() {
        return mainDish;
    }

    public void setMainDish(String mainDish) {
        this.mainDish = mainDish;
    }

    public String getSideDish() {
        return sideDish;
    }

    public void setSideDish(String sideDish) {
        this.sideDish = sideDish;
    }

    public String getDrink() {
        return drink;
    }

    public void setDrink(String drink) {
        this.drink = drink;
    }

    public String getDessert() {
        return dessert;
    }

    public String getAppetizer() {
        return appetizer;
    }
}
