import java.util.Scanner;

public class GameLibraryProgram {
    private Scanner scanner = new Scanner(System.in);
    private GameLibrary library;

    public static void main(String[] args) {
        new GameLibraryProgram().start();
    }

    public void start() {
        library = new GameLibrary();
        int choice = -1;

        while (choice != 0) {
            printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1:
                        library.printGames();
                        break;
                    case 2:
                        transaction(true);
                        break;
                    case 3:
                        transaction(false);
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Error: Unknown option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a number.");
            }
            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("1. Show all games");
        System.out.println("2. Borrow a game");
        System.out.println("3. Return a game");
        System.out.println("0. Exit");
        System.out.print("> ");
    }

    private void transaction(boolean isBorrow) {
        try {
            System.out.print("Game ID: ");
            int id = Integer.parseInt(scanner.nextLine());
            System.out.print("Amount: ");
            int amount = Integer.parseInt(scanner.nextLine());

            if (isBorrow) {
                library.borrowGame(id, amount);
                System.out.println("Game borrowed successfully.");
            } else {
                library.returnGame(id, amount);
                System.out.println("Game returned successfully.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a number.");
        } catch (InvalidAmountException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (GameNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (GameStockException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction finished.");
        }
    }
}