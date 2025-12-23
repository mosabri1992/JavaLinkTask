package chapter10;

public class Zoo {
    public static void main(String[] args) {
        Cat alice= new Cat();
        alice.makeSound();
        alice.scratch();

        Animal pluto=new Dog();
        pluto.makeSound();
        pluto= new Cat();
        ((Cat)pluto).scratch();



    }
}
