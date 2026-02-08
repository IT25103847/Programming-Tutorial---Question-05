class Calculator {
    // Add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Square an integer
    public int square(int n) {
        return n * n;
    }
}

public class CalcDemo {
    public static void main(String[] args) {
        Calculator myCalc = new Calculator();

        // 1. Calculate (3 + 4 + 5 * 7)^2
        int part1 = myCalc.add(3, 4);
        int part2 = myCalc.multiply(5, 7);
        int sum1 = myCalc.add(part1, part2);
        int result1 = myCalc.square(sum1);
        System.out.println("Result 1: " + result1);

        // 2. Calculate (4 + 7)^2 + (8 + 3)^2
        int sumA = myCalc.add(4, 7);
        int sumB = myCalc.add(8, 3);
        int result2 = myCalc.add(myCalc.square(sumA), myCalc.square(sumB));
        System.out.println("Result 2: " + result2);
    }
}