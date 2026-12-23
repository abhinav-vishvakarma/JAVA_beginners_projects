import java.util.Random;
import java.util.Scanner;

public class Guess_No {
    public static void main(String[] args) {
        Random randomNo = new Random();
        Scanner scanner = new Scanner(System.in);
        int guess;
        int max;
        int mini;
        String hints;
        int attempt = 0;
        int RANDOMno;
        System.out.println("Welcome to the GUESS THE NUMBERRRRR");
        System.out.println("would you like to keep hints ? (Answer in Yes or No)");
        hints = scanner.nextLine();
        System.out.println("What range will u like to keep ??");

        System.out.print("minimum:- ");
        mini = scanner.nextInt();
        System.out.print("maximum:- ");
        max = scanner.nextInt();

        if (mini < max) {

            RANDOMno = randomNo.nextInt(mini, max + 1);

            if (hints.equalsIgnoreCase("yes")) {
                do {
                    System.out.printf("Guess a number between %d and %d", mini, max);
                    System.out.println();
                    guess = scanner.nextInt();
                    if (guess > max || guess < mini) {
                        System.out.println("Enter numbers within the range");
                        continue;
                    } else if (guess < RANDOMno) {
                        System.out.println("(hint) TOO LOW!!!");
                    } else if (guess > RANDOMno) {
                        System.out.println("(hint) TOO HIGHH!!!");
                    }

                    else {
                        System.out.println("CORRECTT!!");
                    }
                    attempt++;
                } while (guess != RANDOMno);

                System.out.println("the Random number was " + RANDOMno);
                System.out.println("total No of attempts : " + attempt);
            }

            else if (hints.equalsIgnoreCase("No")) {
                do {
                    System.out.printf("Guess a number between %d and %d", mini, max);
                    System.out.println();
                    guess = scanner.nextInt();

                    if (guess > max || guess < mini) {
                        System.out.println("Enter numbers within the range");
                        continue;
                    }

                    if (guess == RANDOMno) {
                        System.out.println("CORRECTT!!");
                    } else {
                        System.out.println("wrong guess TRY again!!!");
                    }
                    attempt++;
                } while (guess != RANDOMno);

                System.out.println("the Random number was " + RANDOMno);
                System.out.println("total No of attempts : " + attempt);
            } else {
                System.out.println("Please type either yes or no");
            }
        } else {
            System.out.println("your min is greater than max");
        }
           scanner.close();

    }
}
