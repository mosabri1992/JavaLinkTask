package chapter7;

import java.util.Random;

public class Lottery {

    private static final int LENGTH=10;
    private static final int LIMIT=100;

    public static void main(String[] args) {
        int ticket[]=generateNumbers();
        printTicket(ticket);
    }

    public static int[] generateNumbers(){
        int ticket[]=new int[LENGTH];
        Random random=new Random();
        for(int i=0;i<LENGTH ;i++){
            ticket[i]=random.nextInt(LIMIT);
        }
        return ticket;
    }

    public static void printTicket(int [] ticket){
        for (int i=0 ; i<LENGTH ; i++){
            System.out.print(ticket[i]+"  ");
        }
    }
}
