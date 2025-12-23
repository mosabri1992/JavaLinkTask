package chapter9;

public class Square extends Rectangle{



        @Override
        public double calculatePerimeter() {
            return sides*length;
        }

        public static void main(String[] args) {
            chapter9.Square square=new chapter9.Square();
            square.print();
        }


}
