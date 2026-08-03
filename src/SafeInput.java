import java.util.Scanner;


public class SafeInput {
    /**
     *
     * @param pipe   a Scanner opened to read from System.in
     * @param prompt prompt for the user
     * @return a String response that is not zero length
     */
    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = ""; // Set this to zero length. Loop runs until it isn't
        do {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getlnt(Scanner pipe, String prompt) {
        int value = 0;
        boolean gotValue = false;
        do {
            System.out.println("/n" + prompt + ":");
            if (pipe.hasNextInt()) {
                value = pipe.nextInt();
                gotValue = true;
            } else {
                String trash = pipe.next();
                System.out.println("invalid input:" + trash);
            }
            pipe.nextLine();
        } while (!gotValue);
        return value;
    }

    public static double getdouble(Scanner pipe, String prompt) {
        double value = 0;
        boolean gotValue = false;
        do {
            System.out.println("/n" + prompt + ":");
            if (pipe.hasNextDouble()) {
                value = pipe.nextDouble();
                gotValue = true;
            } else {
                String trash = pipe.next();
                System.out.println("invalid input:" + trash);
            }
            pipe.nextLine();
        } while (!gotValue);
        return value;
    }


    public static int getRangedint(Scanner pipe, String prompt, int low, int high) {
        int value = 0;

        while (true) {
            System.out.println("/n" + prompt + "[" + low + "-" + high + "]:");
            if (!pipe.hasNextInt()) {
                System.out.println("Invalid input" + pipe.next());
                continue;
            }
            value = pipe.nextInt();
            if (value < low || value > high) {
                System.out.println("out of range" + value);
                continue;
            }
            pipe.nextLine();
            return value;
        }
    }


    public static boolean getYNConfirm(Scanner pipe, String prompt) {
        String input;
        while (true) {
            System.out.println("/n" + prompt + "[Y/N]");
            input = pipe.nextLine().trim();

            if
            (input.equalsIgnoreCase("y")) {
                return true;
            }
            if
            (input.equalsIgnoreCase("n")) {
                return false;

            }
        }
    }

    public static double getRangeDoubled(Scanner pipe, String prompt, double low, double high) {

        double values = 0.00;
        while (true) {
            System.out.println("/n" + prompt + "[" + low + "-" + high + "]:");
            if (!pipe.hasNextDouble()) {
                System.out.println("Invalid input" + pipe.next());
                continue;
            }
            values = pipe.nextDouble();
            if (values < low || values > high) {
                System.out.println("out of range" + values);
                continue;
            }
            pipe.nextLine();
            return values;
        }
    }

    public static String getRegEXString(Scanner pipe, String prompt, String regEx) {
        String input = "";
        while (true) {
            System.out.println("/n" + prompt + ":");
            input = pipe.nextLine();
            if (input.matches(regEx)) {
                return input;
            }
            System.out.println("invaild input.Must match pattern:" + regEx);
        }
    }
}












