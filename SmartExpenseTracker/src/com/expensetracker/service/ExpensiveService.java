package com.expensetracker.service;
import com.expensetracker.model.Expense;
public class ExpensiveService {

	    private Expense[] expenses = new Expense[100];
	    private int count = 0;

	    // Add Expense
	    public void addExpense(String description, double amount, String category) {

	        if (count >= expenses.length) {
	            System.out.println("Expense limit reached!");
	            return;
	        }

	        expenses[count] = new Expense(description, amount, category);
	        count++;

	        System.out.println("Expense added successfully.");
	    }

	    // View All Expenses
	    public void viewAllExpenses() {

	        if (count == 0) {
	            System.out.println("No expenses found.");
	            return;
	        }

	        System.out.println("All Expenses:");
	        for (int i = 0; i < count; i++) {
	            System.out.println(expenses[i]);
	        }
	    }

	    // View by Category
	    public void viewExpensesByCategory(String category) {

	        boolean found = false;

	        for (int i = 0; i < count; i++) {
	            if (expenses[i].getCategory().equalsIgnoreCase(category)) {
	                if (!found) {
	                    System.out.println("Expenses in category '" + category + "':");
	                }
	                System.out.println(expenses[i]);
	                found = true;
	            }
	        }

	        if (!found) {
	            System.out.println("No expenses found for this category.");
	        }
	    }

	    // Total Expenses
	    public double calculateTotalExpenses() {

	        double total = 0;

	        for (int i = 0; i < count; i++) {
	            total += expenses[i].getAmount();
	        }

	        return total;
	    }

	    // Get count
	    public int getCount() {
	        return count;
	    }
	}
