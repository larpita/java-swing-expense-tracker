package com.expensetracker.file;

import com.expensetracker.model.Expense;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class ExpenseFileManager {

    private static final String FILE_NAME = "expenses.csv";

    public void saveExpenses(ArrayList<Expense> expenses) {

        try (
                FileWriter writer = new FileWriter(FILE_NAME);
                CSVPrinter printer = new CSVPrinter(
                        writer,
                        CSVFormat.DEFAULT
                )
        ) {

            for (Expense expense : expenses) {

                printer.printRecord(
                        expense.getId(),
                        expense.getAmount(),
                        expense.getCategory(),
                        expense.getDescription(),
                        expense.getDate()
                );
            }

        } catch (IOException exception) {

            System.out.println("Error saving expenses.");
        }
    }

    public ArrayList<Expense> loadExpenses() {

        ArrayList<Expense> expenses = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return expenses;
        }

        try (
                FileReader reader = new FileReader(file);
                CSVParser parser = CSVFormat.DEFAULT.parse(reader)
        ) {

            for (CSVRecord record : parser) {

                int id = Integer.parseInt(record.get(0));
                double amount = Double.parseDouble(record.get(1));
                String category = record.get(2);
                String description = record.get(3);
                LocalDate date = LocalDate.parse(record.get(4));

                Expense expense =
                        new Expense(amount, category, description);

                expense.setId(id);
                expense.setDate(date);

                expenses.add(expense);
            }

        } catch (IOException exception) {

            System.out.println("Error loading expenses.");
        }

        return expenses;
    }
    public void exportExpenses(
            ArrayList<Expense> expenses,
            File file) throws IOException {

        try (
                FileWriter writer = new FileWriter(file);
                CSVPrinter printer = new CSVPrinter(
                        writer,
                        CSVFormat.DEFAULT
                )
        ) {

            printer.printRecord(
                    "ID",
                    "Amount",
                    "Category",
                    "Description",
                    "Date"
            );

            for (Expense expense : expenses) {

                printer.printRecord(
                        expense.getId(),
                        expense.getAmount(),
                        expense.getCategory(),
                        expense.getDescription(),
                        expense.getDate()
                );
            }
        }
    }
}