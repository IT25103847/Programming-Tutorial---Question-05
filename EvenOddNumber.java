
class EvenOddNumber {

    // Method that returns true if number is even, false if odd
    boolean findEvenOrOdd(int i) {
        if (i % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}

// Demo class with main method
public class Demo {

    public static void main(String[] args) {

        EvenOddNumber obj = new EvenOddNumber();

        int number = 7; // you can change this value

        boolean result = obj.findEvenOrOdd(number);

        if (result) {
            System.out.println(number + " is an Even number");
        } else {
            System.out.println(number + " is an Odd number");
        }
    }
}