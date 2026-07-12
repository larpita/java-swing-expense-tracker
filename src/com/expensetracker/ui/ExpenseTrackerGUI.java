package com.expensetracker.ui;
import javax.swing.table.DefaultTableModel;

import com.expensetracker.file.ExpenseFileManager;
import com.expensetracker.model.Expense;
import com.expensetracker.service.ExpenseService;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ExpenseTrackerGUI extends JFrame {
    private ExpenseService expenseService;
    private DefaultTableModel tableModel;
    private JTable expenseTable;
    private ExpenseFileManager fileManager;
    private ArrayList<Expense> dateFilteredExpenses = new ArrayList<>();

    private void updateTable(ArrayList<Expense> expenses) {
        tableModel.setRowCount(0);
        for (Expense expense : expenses) {
            tableModel.addRow(new Object[]{
                    expense.getId(),
                    expense.getAmount(),
                    expense.getCategory(),
                    expense.getDescription(),
                    expense.getDate()
            });
        }
    }
    public ExpenseTrackerGUI(){
        expenseService = new ExpenseService();
        fileManager = new ExpenseFileManager();

        ArrayList<Expense> loadedExpenses = fileManager.loadExpenses();

        for (Expense expense : loadedExpenses) {
            expenseService.loadExpense(expense);
        }


        setTitle("Expense Tracker");
        setSize(400,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        JLabel amountLabel = new JLabel("Amount:");
        JTextField amountField = new JTextField();

        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField();

        JLabel descriptionLabel = new JLabel("Description:");
        JTextField descriptionField = new JTextField();

        JButton addButton = new JButton("Add Expense");
        JButton deleteButton = new JButton("Delete Expense");

        JTextField searchField = new JTextField();
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        JButton summaryButton = new JButton("View Summary");
        JTextField dateFilterField = new JTextField();
        JButton filterDateButton = new JButton("Filter by Date");
        JButton exportButton = new JButton("Export Filtered CSV");

// Amount
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(amountLabel, gbc);

        gbc.gridx = 1;
        panel.add(amountField, gbc);

// Category
        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(categoryLabel, gbc);

        gbc.gridx = 1;
        panel.add(categoryField, gbc);

// Description
        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(descriptionLabel, gbc);

        gbc.gridx = 1;
        panel.add(descriptionField, gbc);

// Add Expense
        gbc.gridx = 1;
        gbc.gridy = 3;
        panel.add(addButton, gbc);

// Search
        gbc.gridx = 0;
        gbc.gridy = 4;
        panel.add(new JLabel("Search Category:"), gbc);

        gbc.gridx = 1;
        panel.add(searchField, gbc);

// Buttons
        gbc.gridx = 0;
        gbc.gridy = 5;
        panel.add(searchButton, gbc);

        gbc.gridx = 1;
        panel.add(showAllButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        panel.add(deleteButton, gbc);

        gbc.gridx = 1;
        panel.add(summaryButton, gbc);

        gbc.gridx = 0;
        gbc.gridy = 7;
        panel.add(new JLabel("Filter Date (YYYY-MM-DD):"), gbc);

        gbc.gridx = 1;
        panel.add(dateFilterField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 8;
        panel.add(filterDateButton, gbc);

        gbc.gridx = 1;
        panel.add(exportButton, gbc);


        addButton.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String category = categoryField.getText();
                String description = descriptionField.getText();
                Expense expense = new Expense(amount, category, description);
                int expenseId = expenseService.addExpense(expense);
                if (expenseId == -1) {
                    JOptionPane.showMessageDialog(
                            this,
                            "Amount must be greater than 0 and category cannot be empty."
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "Expense Added Successfully!\nID: " + expenseId
                    );

                    updateTable(expenseService.getAllExpenses());
                    searchField.setText("");
                    fileManager.saveExpenses(expenseService.getAllExpenses());
                    amountField.setText("");
                    categoryField.setText("");
                    descriptionField.setText("");


                }
            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please enter a valid amount."
                );
            }
        });
        String[] columnNames = {
                "ID",
                "Amount",
                "Category",
                "Description",
                "Date"
        };
        deleteButton.addActionListener(e -> {
            int selectedRow = expenseTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please select an expense to delete."
                );
                return;
            }
            int expenseId = (int) tableModel.getValueAt(selectedRow, 0);
            boolean isDeleted = expenseService.deleteExpense(expenseId);
            if (isDeleted) {
                tableModel.removeRow(selectedRow);
                JOptionPane.showMessageDialog(
                        this,
                        "Expense deleted successfully!"
                );
                fileManager.saveExpenses(expenseService.getAllExpenses());
            }
        });
        searchButton.addActionListener(e -> {
            String category = searchField.getText();
            ArrayList<Expense> matchingExpenses =
                    expenseService.searchByCategory(category);

            updateTable(matchingExpenses);
            if (matchingExpenses.isEmpty()) {
                JOptionPane.showMessageDialog(
                        this,
                        "No expenses found."
                );
            }
        });
        showAllButton.addActionListener(e -> {
            updateTable(expenseService.getAllExpenses());
            searchField.setText("");
        });
        summaryButton.addActionListener(e -> {
            HashMap<String, Double> categoryTotals =
                    expenseService.calculateCategoryTotals();
            double grandTotal =
                    expenseService.calculateGrandTotal();
            String summary = "Expense Summary\n\n";
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                summary += entry.getKey()
                        + " : ₹"
                        + entry.getValue()
                        + "\n";
            }
            summary += "\nGrand Total: ₹" + grandTotal;
            JOptionPane.showMessageDialog(
                    this,
                    summary
            );
        });

        filterDateButton.addActionListener(e -> {

            try {

                LocalDate date =
                        LocalDate.parse(dateFilterField.getText().trim());

                dateFilteredExpenses =
                        expenseService.filterByDate(date);

                updateTable(dateFilteredExpenses);

                if (dateFilteredExpenses.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            this,
                            "No expenses found for this date."
                    );
                }

            } catch (Exception exception) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter date in YYYY-MM-DD format."
                );
            }
        });

        exportButton.addActionListener(e -> {

            if (dateFilteredExpenses.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Filter expenses by date before exporting."
                );

                return;
            }

            String fileName =
                    dateFilterField.getText().trim()
                            + "-expenses.csv";

            File file = new File(fileName);

            try {

                fileManager.exportExpenses(
                        dateFilteredExpenses,
                        file
                );

                JOptionPane.showMessageDialog(
                        this,
                        "Expenses exported successfully!\nFile: " + fileName
                );

            } catch (IOException exception) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error exporting expenses."
                );
            }
        });

        tableModel = new DefaultTableModel(columnNames, 0){
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        expenseTable = new JTable(tableModel);
        updateTable(expenseService.getAllExpenses());
        JScrollPane scrollPane = new JScrollPane(expenseTable);
        add(panel,BorderLayout.NORTH);
        add(scrollPane,BorderLayout.CENTER);
        setVisible(true);
    }
}
