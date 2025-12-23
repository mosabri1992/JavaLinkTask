package chapter10;

public class Fruit {
    protected int calories=10;
    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }



    public void makeJuice(){
        System.out.println("Juice made");
    }
}
