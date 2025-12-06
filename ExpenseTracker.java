import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Expense {
    private String date;
    private String category;
    private String description;
    private double amount;

    public Expense(String date, String category, String description, double amount) {
        this.date = date;
        this.category = category;
        this.description = description;
        this.amount = amount;
    }

    public String getDate() { return date; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public double getAmount() { return amount; }
}

public class ExpenseTracker {

    private static List<Expense> expenses = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            printMainMenu();
            choice = getIntInput("Choose option: ");

            switch (choice) {
                case 1 -> addExpense();
                case 2 -> {
                    viewExpenses(expenses);
                    categorySummary(expenses);
                }
                case 3 -> searchByDate();
                case 4 -> deleteExpense();
                case 5 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice. Please choose 1–5.");
            }

        } while (choice != 5);
    }

    // ---------------------- SAFE INTEGER INPUT ----------------------

    private static int getIntInput(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // ---------------------- MAIN MENU ----------------------

    private static void printMainMenu() {
        System.out.println("\n====== EXPENSE TRACKER ======");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. Search Expenses by Date");
        System.out.println("4. Delete Expense");
        System.out.println("5. Exit");
    }

    // ---------------------- ADD EXPENSE ----------------------

    private static void addExpense() {
        System.out.print("Enter date (YYYY-MM-DD): ");
        String date = scanner.nextLine();

        System.out.print("Enter category (Food, Transport, Bills, etc.): ");
        String category = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        double amount;
        while (true) {
            System.out.print("Enter amount: ");
            String amtInput = scanner.nextLine();

            try {
                amount = Double.parseDouble(amtInput);
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Enter a number.");
            }
        }

        expenses.add(new Expense(date, category, description, amount));
        System.out.println("✔ Expense Added!");
    }

    // ---------------------- VIEW EXPENSES ----------------------

    private static void viewExpenses(List<Expense> list) {
        if (list.isEmpty()) {
            System.out.println("\nNo expenses found.");
            return;
        }

        System.out.println("\n==================== EXPENSE LIST ====================");
        System.out.printf("%-5s %-12s %-15s %-25s %-15s\n",
                "ID", "DATE", "CATEGORY", "DESCRIPTION", "AMOUNT (₱)");
        System.out.println("-----------------------------------------------------------------------");

        for (int i = 0; i < list.size(); i++) {
            Expense e = list.get(i);
            System.out.printf("%-5d %-12s %-15s %-25s %-15.2f\n",
                    i, e.getDate(), e.getCategory(), e.getDescription(), e.getAmount());
        }
    }

    // ---------------------- CATEGORY SUMMARY ----------------------

    private static void categorySummary(List<Expense> list) {
        if (list.isEmpty()) return;

        Map<String, Double> summary = new HashMap<>();

        for (Expense e : list) {
            summary.put(e.getCategory(),
                    summary.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }

        System.out.println("\n====== CATEGORY SUMMARY ======");
        for (var entry : summary.entrySet()) {
            System.out.printf("%-15s : ₱%.2f\n", entry.getKey(), entry.getValue());
        }
    }

    // ---------------------- SEARCH BY DATE ----------------------

    private static void searchByDate() {
        System.out.print("Enter date to search (YYYY-MM-DD): ");
        String searchDate = scanner.nextLine();

        List<Expense> results = new ArrayList<>();

        for (Expense e : expenses) {
            if (e.getDate().equals(searchDate)) {
                results.add(e);
            }
        }

        System.out.println("\n==================== SEARCH RESULTS ====================");

        if (results.isEmpty()) {
            System.out.println("No expenses found for: " + searchDate);
        } else {
            System.out.println("Expenses on " + searchDate + ":");
            viewExpenses(results);
            categorySummary(results);
        }
    }

    // ---------------------- DELETE EXPENSE ----------------------

    private static void deleteExpense() {
        viewExpenses(expenses);
        if (expenses.isEmpty()) return;

        int id = getIntInput("Enter expense ID to delete: ");

        if (id >= 0 && id < expenses.size()) {
            expenses.remove(id);
            System.out.println("✔ Expense Removed!");
        } else {
            System.out.println("Invalid ID.");
        }
    }
}
