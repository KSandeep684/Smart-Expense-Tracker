package com.expensetracker.model;

public class Expense {
	private String description;
	private double amount;
	private String category;
	
	public String getDescription() {
		return description;
	}
	public double getAmount() {
		return amount;
	}

	public String getCategory() {
		return category;
	}
	
	public Expense(String description, double amount, String category) {
		this.description=description;
		this.amount=amount;
		this.category=category;
	}
	@Override
    public String toString() {
        return description + " - " + amount + " (" + category + ")";
    }

}
