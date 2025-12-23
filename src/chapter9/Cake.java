package chapter9;

public class Cake {
    public String getFlavor() {
        return flavor;
    }

    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    protected String flavor;
    protected int price;

    public Cake(String flavor){
        this.flavor=flavor;
    }

}


