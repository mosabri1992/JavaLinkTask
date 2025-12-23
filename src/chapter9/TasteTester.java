package chapter9;

public class TasteTester {

    public static void main(String[] args) {
        Cake cake=new Cake("Chocolate");
        cake.setPrice(50);

        BirthdayCake birthdayCake=new BirthdayCake("Strawberry");
        birthdayCake.setPrice(100);

        WeddingCake weddingCake=new WeddingCake("Chocolate");
        weddingCake.setPrice(150);

        System.out.println(cake.flavor+" "+cake.getPrice());
        System.out.println(birthdayCake.flavor+" "+birthdayCake.getPrice());
        System.out.println(weddingCake.flavor+" "+weddingCake.getPrice());
    }
}
