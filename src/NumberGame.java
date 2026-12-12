
    import java.util.Scanner;
import java.util.Random;

    class NumberGame {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            Random r = new Random();

            int number = r.nextInt(100) + 1;
            int guess;

            System.out.println("Welcome to Number Guessing Game!");
            System.out.println("Guess a number between 1 and 100");

            do {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();

                if (guess > number) {
                    System.out.println("Its High! Try Again.");
                }
                else if (guess < number) {
                    System.out.println("Its Low! Try Again.");
                }
                else {
                    System.out.println("Congratulations! You guessed it.");
                }

            } while (guess != number);

            sc.close();
        }
    }

