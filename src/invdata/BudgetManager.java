package invdata;


// Program to manage personal budget by calculating expenses, net income, and checking if savings goals are met

import java.util.ArrayList;
import java.util.Scanner;

public class BudgetManager {

    // Main method - Entry point of the program
    public static void main(String[] args) {
        // Create a scanner object to take user input
        Scanner input = new Scanner(System.in);

        // Variable to store user's monthly income
        double income;

        // List to store different expense amounts
        ArrayList<Double> expenses = new ArrayList<>();

        // Variable to store the user's savings goal
        double savingsGoal;

        // Prompt user to enter their monthly income
        System.out.print("Enter your monthly income: ");
        income = input.nextDouble();

        // Variable to store individual expense
        double expense;

        // Loop to allow user to input multiple expenses
        System.out.println("Enter your expenses (enter -1 to stop): ");
        while (true) {
            System.out.print("Enter expense: ");
            expense = input.nextDouble();

            // Condition to exit the loop if user enters -1
            if (expense == -1) {
                break;
            }

            // Add the expense to the list of expenses
            expenses.add(expense);
        }

        // Prompt user to enter their savings goal
        System.out.print("Enter your savings goal: ");
        savingsGoal = input.nextDouble();

        // Calculate total expenses by summing up the values in the expenses list
        double totalExpenses = 0;
        for (double exp : expenses) {
            totalExpenses += exp;
        }

        // Calculate net income by subtracting total expenses from income
        double netIncome = income - totalExpenses;

        // Display the budget summary
        System.out.println("Budget Summary:");
        System.out.println("Income: $" + income);
        System.out.println("Total Expenses: $" + totalExpenses);
        System.out.println("Net Income: $" + netIncome);

        // Check if net income is greater than or equal to the savings goal
        if (netIncome >= savingsGoal) {
            // If yes, calculate remaining amount and inform the user
            double remainingAmount = netIncome - savingsGoal;
            System.out.println("You are on track to save $" + remainingAmount);
        } else {
            // If no, calculate the deficit and inform the user to adjust their budget
            double deficit = savingsGoal - netIncome;
            System.out.println("You need to adjust your budget by $" + deficit + " to meet your savings goal.");
        }

        // Close the scanner object to prevent resource leak
        input.close();
    }
}

