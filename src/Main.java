import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<String> inventory = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        initiateInventory();
        promptMenu();
    }

    public static void initiateInventory() {
        inventory.add("Sword");
        inventory.add("Toxic potion");
        inventory.add("steel helmet");
        inventory.add("Thunderfury");
        inventory.add("Ashes");
    }

    public static void promptMenu() {
        while (true) {
            printToConsole("""
                    ----------- MENU ----------
                    1... Show inventory
                    2... Add item
                    3... Remove item
                    
                    0... Exit
                    ---------------------------
                    """);
            System.out.print("Choice: ");
            int userInput = input.nextInt();
            input.nextLine();
            switch (userInput) {
                case 1:
                    printInventory();
                    waitForUser();
                    break;
                case 2:
                    addItem();
                    break;
                case 3:
                    removeItem();
                    break;
                default:
                    return;
            }
        }
    }

    private static void removeItem() {
        printInventory();
        printToConsole("\nPlease enter the number of the item you would like to remove.", false);
        System.out.print("Choice: ");
        int userInput = (input.nextInt() - 1);
        inventory.remove(inventory.get(userInput));
    }

    private static void addItem() {
        printToConsole("---------- ADD ITEM ----------");
        printToConsole("Please enter the item you want to add.", false);
        System.out.print("Choice: ");
        inventory.add(input.nextLine());
    }

    private static void printInventory() {
        int n = 1;
        printToConsole("---------- INVENTORY ----------");
        for (String item : inventory) {
            printToConsole(n + ": " + item, false);
            n++;
        }
        printToConsole("-------------------------------", false);
    }

    public static void clearConsole() {
        for (int n = 0; n < 20; n++) {
            System.out.println();
        }
    }

    public static void waitForUser() {
        System.out.println("Press enter to continue...");
        input.nextLine();
    }

    public static void printToConsole(String text, boolean clear) {
        if (clear) {
            clearConsole();
        }
        System.out.println(text);
    }

    public static void printToConsole(String text) {
        printToConsole(text, true);
    }

}