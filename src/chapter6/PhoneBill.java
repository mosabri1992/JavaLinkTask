package chapter6;

public class PhoneBill {

    private static  final double overageFee=0.25;
    private static final double tax=0.15;

    private int id;
    private double baseCost;
    private int allotedMinutes;
    private int minutesUsed;

    public PhoneBill(){

    }
    public PhoneBill(int id){
        this.id=id;


    }
    public  PhoneBill(int id,double baseCost,int allotedMinutes,int minutesUsed){
        this.id=id;
        this.baseCost=baseCost;
        this.allotedMinutes=allotedMinutes;
        this.minutesUsed=minutesUsed;
    }

    public double calculateOverage(){
        if (minutesUsed>allotedMinutes){
            return overageFee*(minutesUsed-allotedMinutes);
        }
        else return 0;
    }

    public double calculateTax(){
        return (tax*baseCost)+(tax*calculateOverage());
    }
    public double calculateTotal(){
        return baseCost+calculateOverage()+calculateTax();
    }

    public void printBill(){
        double overage=calculateOverage();
        double tax=calculateTax();
        double total=calculateTotal();
        System.out.println("ID : "+ id);
        System.out.println("Base Cost: "+baseCost);
        System.out.println("Overage Fees: "+overage);
        System.out.println("Tax: "+tax);
        System.out.println("Total is: "+total);

    }

    public static void main(String[] args) {
        PhoneBill phoneBill=new PhoneBill(100,23.5,200,250);
        phoneBill.printBill();
    }



}
