public class Main {

    public static void main(String[] args)
    {

        // Declarations
        double initialBalance = 5000;
        double firstInterest;
        double firstBalance;
        double secondInterest;
        final double INTEREST_RATE = 0.17;

        // Calculate and display the interest due after one month
        firstInterest = initialBalance * INTEREST_RATE;
        System.out.println("The interest due after one month is " + firstInterest);

        // Calculate and display the interest due after two month
        firstBalance = initialBalance + firstInterest;
        secondInterest = firstBalance * INTEREST_RATE;
        System.out.println("The interest due after two month is " + secondInterest);

    }
}