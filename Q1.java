public class Q1 {
    public static void main(String[] args) {

        int miles = 26;
        int yards = 385;
        double kilometers;

        // Convert yards to miles first
        double totalMiles = miles + (yards / 1760.0);

        // Convert miles to kilometers
        kilometers = totalMiles * 1.609;

        System.out.println("Total distance in kilometers = " + kilometers);
    }
}