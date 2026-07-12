package com.expensetracker.file;

import com.expensetracker.model.Expense;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseFileManager {

    private static final String FILE_NAME = "expenses.csv";

        public void saveExpenses(ArrayList<Expense> expenses) {

            try {

                FileWriter writer = new FileWriter(FILE_NAME);

                for (Expense expense : expenses) {

                    writer.write(
                            expense.getId() + "," +
                                    expense.getAmount() + "," +
                                    expense.getCategory() + "," +
                                    expense.getDescription() +
                                    "\n"
                    );
                }

                writer.close();

            } catch (IOException exception) {

                System.out.println("Error saving expenses.");
            }
        }
    public ArrayList<Expense> loadExpenses() {

        ArrayList<Expense> expenses = new ArrayList<>();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return expenses;
            }

            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();

                String[] data = line.split(",",4);

                int id = Integer.parseInt(data[0]);
                double amount = Double.parseDouble(data[1]);
                String category = data[2];
                String description = data.length>3?data[3]:"";

                Expense expense =
                        new Expense(amount, category, description);

                expense.setId(id);

                expenses.add(expense);
            }

            scanner.close();

        } catch (IOException exception) {

            System.out.println("Error loading expenses.");

        }

        return expenses;
    }
}

