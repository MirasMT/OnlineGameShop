import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameDAO dao = new GameDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Genre: ");
                    String genre = scanner.nextLine();
                    System.out.print("Enter Price($): ");
                    double price = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Enter Developer: ");
                    String dev = scanner.nextLine();
                    System.out.print("Enter Release Year: ");
                    int year = scanner.nextInt();
                    System.out.print("Enter Rating (0-10): ");
                    double rating = scanner.nextDouble();

                    dao.createGame(title, genre, price, dev, year, rating);
                    break;
                case 2:
                    List<Game> games = dao.getAllGames();
                    for (Game g : games) System.out.println(g);
                    break;
                case 3:
                    System.out.print("Enter ID: ");
                    int id = scanner.nextInt();
                    Game g = dao.getGameById(id);
                    if (g != null) System.out.println(g);
                    else System.out.println("Not found.");
                    break;
                case 4:
                    System.out.print("Enter ID to update: ");
                    int updateId = scanner.nextInt();
                    System.out.print("Enter new price: ");
                    double newPrice = scanner.nextDouble();
                    dao.updateGame(updateId, newPrice);
                    break;
                case 5:
                    System.out.print("Enter ID to delete: ");
                    int delId = scanner.nextInt();
                    dao.deleteGame(delId);
                    break;
                case 6:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
    static void printMenu(){
        System.out.println("\n--- Online Game Store Menu ---");
        System.out.println("1. Create the game");
        System.out.println("2. Show all games");
        System.out.println("3. Get a game by ID");
        System.out.println("4. Update price of the game");
        System.out.println("5. Delete the game");
        System.out.println("6. Exit");
        System.out.print("Choose option: ");
    }
}
