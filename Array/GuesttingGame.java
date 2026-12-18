//Geustting name 
//Guesss a number between 1 to 100;  

//your number is higher (user enter 76)
//your numbetr is lower (user enter 34)
// you are win congracu;ationnj 3 try (user enter 45)
//two model computer model or local model (which enter fixed number 
//computer model random number generate beween 1 to 100

import java.util.Random;
    import java.util.Scanner;

    public class GuesttingGame {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            Random random = new Random();

            System.out.println("=== Guessing Game ===");
            System.out.println("Select Game Mode:");
            System.out.println("1. Computer Mode (Random number between 1 and 100)");
            System.out.println("2. Local Mode (Enter a fixed number)");

            int mode = 0;
            while (true) {
                System.out.print("Enter mode (1 or 2): ");
                if (!scanner.hasNext()) {
                    scanner.close();
                    return;
                }
                if (scanner.hasNextInt()) {
                    mode = scanner.nextInt();
                    if (mode == 1 || mode == 2) {
                        break;
                    }
                    System.out.println("Invalid choice. Please enter 1 or 2.");
                } else {
                    System.out.println("Invalid input. Please enter 1 or 2.");
                    scanner.next();
                }
            }

            int secretNumber;
            if (mode == 1) {
                secretNumber = random.nextInt(100) + 1;
                System.out.println("Computer has chosen a number between 1 and 100.");
            } else {
                // Note: You can also hardcode a fixed number here, e.g., int secretNumber = 45;
                while (true) {
                    System.out.print("Enter the fixed secret number (1 to 100): ");
                    if (!scanner.hasNext()) {
                        scanner.close();
                        return;
                    }
                    if (scanner.hasNextInt()) {
                        secretNumber = scanner.nextInt();
                        if (secretNumber >= 1 && secretNumber <= 100) {
                            break;
                        }
                        System.out.println("Please enter a number between 1 and 100.");
                    } else {
                        System.out.println("Invalid input. Please enter an integer.");
                        scanner.next();
                    }
                }
            }

            int attempts = 0;
            while (true) {
                System.out.print("Guess a number between 1 to 100: ");
                if (!scanner.hasNext()) {
                    break;
                }
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input. Please enter a valid integer.");
                    scanner.next();
                    continue;
                }

                int guess = scanner.nextInt();
                if (guess < 1 || guess > 100) {
                    System.out.println("Please guess a number between 1 and 100.");
                    continue;
                }

                attempts++;
                if (guess > secretNumber) {
                    System.out.println("Your number is higher!");
                } else if (guess < secretNumber) {
                    System.out.println("Your number is lower!");
                } else {
                    System.out.println("Congratulations! You win in " + attempts + (attempts == 1 ? " try!" : " tries!"));
                    break;
                }
            }
    
            scanner.close();
        }
    }

  
  