package week02_flow_control.Project;
import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){

        //Create a guessing game

        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        boolean menuValid = false;
        boolean play = false;
        int menuOption = 0;

        System.out.println("==== GUESS THE NUMBER ====");
        do {
            System.out.println("1 - play");
            System.out.println("2 - leave");
            if (sc.hasNextInt()) {
                menuOption = sc.nextInt();
            } else {
                sc.next();
            }


            switch (menuOption) {
                case 1 -> {
                    play = true;
                    menuValid = true;
                }
                case 2 -> menuValid = true;

                default -> System.out.println("Invalid option! Try again.");
            }

        } while (!menuValid);

        if (!play) {
            System.out.println("Leaving.....");
        }

        while (play) {

            int maxHealth = 0;
            int difficulty = 0;
            boolean difficultyValid = false;
            int difficultyOption = 0;

            System.out.println("Choose the difficulty:");

            do {

                System.out.println("1 - Easy");
                System.out.println("2 - Normal");
                System.out.println("3 - Hard");
                System.out.println("4 - leave");

                if (sc.hasNextInt()) {
                    difficultyOption = sc.nextInt();
                } else {
                    sc.next();
                }

                switch (difficultyOption) {
                    case 1 -> {
                        difficulty = 10;
                        maxHealth = 5;
                        difficultyValid = true;
                    }
                    case 2 -> {
                        difficulty = 100;
                        maxHealth = 7;
                        difficultyValid = true;
                    }
                    case 3 -> {
                        difficulty = 1000;
                        maxHealth = 10;
                        difficultyValid = true;
                    }
                    case 4 -> {
                        System.out.println("Leaving.....");
                        play = false;
                        difficultyValid = true;
                    }
                    default -> System.out.println("Invalid option! Try again.");
                }

            } while (!difficultyValid);

            if (!play) {
                continue;
            }

            boolean isNumber = false;
            boolean won = false;
            boolean lost = false;
            int health = maxHealth;

            int number = rand.nextInt(difficulty) + 1;
            System.out.println("==== GUESS THE NUMBER ====");

            while (true) {

                int guessNumber = 0;

                if (health == 0) {
                    lost = true;
                    break;
                }

                System.out.println("Health: " + health);

                while (!isNumber) {
                    System.out.println("Type a number");

                    if (sc.hasNextInt()) {

                        guessNumber = sc.nextInt();
                        if (guessNumber < 1 || guessNumber > difficulty) {
                            System.out.printf("Invalid number! (1 to %d)%n", difficulty);
                        } else {
                            isNumber = true;
                        }

                    } else {
                        System.out.println("That is not a number!");
                        sc.next();
                    }
                }

                if (guessNumber == number) {
                    won = true;
                    break;
                }

                if (guessNumber < number) {
                    System.out.println("Your number is smaller.");
                } else if (guessNumber > number) {
                    System.out.println("Your number is bigger.");
                }

                health--;
                isNumber = false;
            }

            int attemptsUsed = maxHealth - health + 1;
            int score = (maxHealth - attemptsUsed + 1) * 100 * difficultyOption;

            if (lost) {
                System.out.println("You lost!");
                System.out.printf("The number was: %d%n", number);
            }

            if (won) {
                System.out.println("You won! Congrats!");
                System.out.println("The number was: " + number);
                System.out.println("Score: " + score);
            }

            while (true) {

                System.out.println();

                String option;
                System.out.println("Do you want to play again? (y/n)");
                option = sc.next();

                if (option.equalsIgnoreCase("y")) {
                    break;
                } else if (option.equalsIgnoreCase("n")) {
                    System.out.println("Thanks for playing!");
                    play = false;
                    break;
                } else {
                    System.out.println("Invalid option! Try again.");
                }
            }
        }
    }
}
