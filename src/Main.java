/**
*****************************************************************************************************
* By writing your name in the space provided below, you are honouring the CIS academic honesty pledge 
* “I have neither given nor received unauthorized aid on this piece of work.”
* NAME: Victor
*****************************************************************************************************
*/

public class Main {

    public static void main(String[] args) {
        int sumTwo = add(3, 8);
        System.out.println(sumTwo);

        int sumFour = add(3, 8, 4, 9);
        System.out.println(sumFour);

        String morningMessage = morningGreeting("Toby Fox");
        System.out.println(morningMessage);

        String afternoonMessage = afternoonGreeting("Mac Miller");
        System.out.println(afternoonMessage);

        String tripled = triple("oohbaby");
        System.out.println(tripled);

        double halved = half(8);
        System.out.println(halved);

        int rounded = roundPositiveValueToNearestInteger(8.5);
        System.out.println(rounded);

        int roundedNeg = roundNegativeValueToNearestInteger(-8.49);
        System.out.println(roundedNeg);

    }

    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    public static String morningGreeting(String name) {
        return "Good morning " + name + " !";
    }

    public static String afternoonGreeting(String name) {
        return "Good afternoon " + name + " !";
    }

    public static String triple(String text) {
        return text + text + text;
    }

    public static double half(int number) {
        return number / 2.0;
    }

    public static int roundPositiveValueToNearestInteger(double value) {
        return (int) (value + 0.5);
    }

    public static int roundNegativeValueToNearestInteger(double value) {
        return (int) (value - 0.5);
    }


    // 1. add

    // 2. add

    // 3. morningGreeting

    // 4. afternoonGreeting

    // 5. triple

    // 6. half

    // 7. roundPositiveValueToNearestInteger

    // 8. roundNegativeValueToNearestInteger
}
