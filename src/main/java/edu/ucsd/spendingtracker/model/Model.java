package edu.ucsd.spendingtracker.model;

import edu.ucsd.spendingtracker.repository.ExpenseRepository;
import java.util.List;

public class Model {
    private final ExpenseRepository repository;

    public Model(ExpenseRepository repository) {
        this.repository = repository;
    }

    public void addExpense(Expense e) {
        repository.addExpense(e);
    }

    public List<Expense> getExpenses() {
        return repository.getExpenses();
    }
    public double getTotalSpending() {
        return repository.getTotal();
    }
}

    