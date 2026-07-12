package com.expensetracker.service;

import com.expensetracker.model.Expense;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class ExpenseService {

    private ArrayList<Expense> expenses;
    private int nextId = 1;

    public ExpenseService() {
        expenses = new ArrayList<>();
    }

    public int addExpense(Expense expense) {

        if (expense.getAmount() <= 0) {
            return -1;
        }
        if (expense.getCategory() == null) {
            return -1;
        }

        String category = expense.getCategory().trim();

        if (category.isEmpty()) {
            return -1;
        }

        category = category.substring(0, 1).toUpperCase()
                + category.substring(1).toLowerCase();

        expense.setCategory(category);
        expense.setId(nextId);
        expense.setDate(LocalDate.now());

        nextId++;

        expenses.add(expense);

        return expense.getId();
    }

    public ArrayList<Expense> getAllExpenses() {
        return expenses;
    }

    public boolean deleteExpense(int id) {

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).getId() == id) {
                expenses.remove(i);
                return true;
            }
        }

        return false;
    }

    public ArrayList<Expense> searchByCategory(String category) {

        ArrayList<Expense> matchingExpenses = new ArrayList<>();

        String searchCategory = category.trim();

        for (Expense expense : expenses) {

            if (expense.getCategory().equalsIgnoreCase(searchCategory)) {
                matchingExpenses.add(expense);
            }
        }

        return matchingExpenses;
    }

    public HashMap<String, Double> calculateCategoryTotals() {

        HashMap<String, Double> totals = new HashMap<>();

        for (Expense expense : expenses) {

            String category = expense.getCategory();
            double amount = expense.getAmount();

            if (totals.containsKey(category)) {

                double currentTotal = totals.get(category);

                totals.put(category, currentTotal + amount);

            } else {

                totals.put(category, amount);
            }
        }

        return totals;
    }

    public double calculateGrandTotal() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }
    public void loadExpense(Expense expense) {

        expenses.add(expense);

        if (expense.getId() >= nextId) {
            nextId = expense.getId() + 1;
        }
    }
    public ArrayList<Expense> filterByDate(LocalDate date) {

        ArrayList<Expense> filteredExpenses = new ArrayList<>();

        for (Expense expense : expenses) {

            if (expense.getDate().equals(date)) {
                filteredExpenses.add(expense);
            }
        }

        return filteredExpenses;
    }
}