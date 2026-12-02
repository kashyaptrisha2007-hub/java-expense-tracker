import java.util.Scanner;

public class ExpenseTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter category (e.g. Food): ");
        String category = input.nextLine();

        System.out.print("Enter amount in rupees: ");
        int amount = input.nextInt();

        System.out.println("Expense: " + category + " - Rs. " + amount);
        input.close();
    }
}
