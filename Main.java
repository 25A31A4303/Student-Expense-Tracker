import java.util.ArrayList;
import java.util.Scanner;

class Expense {
    private String category;
    private String description;
    private double amount;

    public Expense(String category, String description, double amount) {
        this.category = category;
        this.description = description;
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }
}

public class Main {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void addExpense() {
        System.out.print("Enter expense category: ");
        String category = sc.nextLine();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        System.out.print("Enter amount (Rs.): ");

        try {
            double amount = Double.parseDouble(sc.nextLine());

            if (!Double.isFinite(amount) || amount <= 0) {
                System.out.println("Please enter a valid positive amount.");
                return;
            }

            expenses.add(new Expense(category, description, amount));
            System.out.println("Expense added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
        }
    }

    public static void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found!");
            return;
        }

        System.out.println("\n----- EXPENSE DETAILS -----");

        for (int i = 0; i < expenses.size(); i++) {
            Expense e = expenses.get(i);

            System.out.println("\nExpense " + (i + 1));
            System.out.println("Category: " + e.getCategory());
            System.out.println("Description: " + e.getDescription());
            System.out.printf("Amount: Rs. %.2f%n", e.getAmount());
        }
    }

    public static void calculateTotal() {
        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.printf("Total Expenses: Rs. %.2f%n", total);
    }

    public static void main(String[] args) {

        int choice = 0;

        System.out.println("================================");
        System.out.println("    STUDENT EXPENSE TRACKER");
        System.out.println("================================");

        while (choice != 4) {

            System.out.println("\n1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Total Expenses");
            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addExpense();
                        break;

                    case 2:
                        viewExpenses();
                        break;

                    case 3:
                        calculateTotal();
                        break;

                    case 4:
                        System.out.println("Thank you for using Student Expense Tracker!");
                        break;

                    default:
                        System.out.println("Invalid choice! Please try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
            }
        }

        sc.close();
    }
}
