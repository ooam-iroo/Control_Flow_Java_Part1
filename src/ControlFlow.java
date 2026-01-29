import java.util.Scanner;

public class ControlFlow {
    public static void main(String args[]) {
        Scanner sacnner = new Scanner(System.in);

        long number;
        while (true) {
            System.out.print("Enter a Number: ");
            number = sacnner.nextLong();

            if (number > 0)
                System.out.println("Positive");
            else if (number < 0)
                System.out.println("Negative");
            else
                System.out.println("Zero");

            System.out.println("-----------------");
        }
    }
}
