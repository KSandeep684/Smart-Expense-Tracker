package com.expensetracker.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.expensetracker.service.ExpensiveService;

public class ExpenseTrackerApp {

    private static Scanner scanner = new Scanner(System.in);
    private static ExpensiveService service = new ExpensiveService();

    public static void main(String[] args) {

        while (true) {
            showMenu();

            int choice = readIntInput("Enter your choice: ");
            handleUserChoice(choice);
        }
    }

    private static void showMenu() {
        System.out.println("\nExpense Tracker Menu:");
        System.out.println("1. Add Expense");
        System.out.println("2. View All Expenses");
        System.out.println("3. View Expenses by Category");
        System.out.println("4. Calculate Total Expenses");
        System.out.println("5. Exit");
    }

    private static void handleUserChoice(int choice) {

        switch (choice) {

            case 1:
                String desc = readStringInput("Enter description: ");
                double amount = readDoubleInput("Enter amount: ");
                String category = readStringInput("Enter category: ");
                service.addExpense(desc, amount, category);
                break;

            case 2:
                service.viewAllExpenses();
                break;

            case 3:
                String cat = readStringInput("Enter category: ");
                service.viewExpensesByCategory(cat);
                break;

            case 4:
                double total = service.calculateTotalExpenses();
                System.out.println("Total Expenses: " + total);
                break;

            case 5:
                System.out.println("Exiting application...");
                System.exit(0);

            default:
                System.out.println("Invalid choice!");
        }
    }

    private static String readStringInput(String message) {
        System.out.print(message);
        return scanner.next();
    }

    private static double readDoubleInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter a number.");
                scanner.next(); // clear invalid input
            }
        }
    }

    private static int readIntInput(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter a number.");
                scanner.next();
            }
        }
    }
}