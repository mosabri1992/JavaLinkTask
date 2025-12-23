package chapter10;

public class Market {
    public static void main(String[] args) {
        Fruit orange=new Fruit();
        orange.makeJuice();

        Fruit apple=new Apple();
        apple.makeJuice();
        ((Apple)apple).removeSeeds();


        Banana banana=new Banana();
        banana.makeJuice();
        banana.peel();


    }
}
