package com.example.expensetracker.service;

import com.example.expensetracker.dto.ExpenseRequest;
import com.example.expensetracker.dto.ExpenseResponse;
import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.exception.ResourceNotFoundException;
import com.example.expensetracker.mapper.ExpenseMapper;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public ExpenseResponse createExpense(ExpenseRequest request) {
        Expense expense = ExpenseMapper.toEntity(request);
        Expense saved = expenseRepository.save(expense);
        return ExpenseMapper.toResponse(saved);
    }

    public List<ExpenseResponse> getAllExpenses() {
        return expenseRepository.findAll()
                .stream()
                .map(ExpenseMapper::toResponse)
                .toList();
    }

    public ExpenseResponse getExpenseById(Long id) {
        Expense expense = findOrThrow(id);
        return ExpenseMapper.toResponse(expense);
    }

    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {
        Expense expense = findOrThrow(id);
        ExpenseMapper.updateEntity(expense, request);
        Expense updated = expenseRepository.save(expense);
        return ExpenseMapper.toResponse(updated);
    }

    public void deleteExpense(Long id) {
        Expense expense = findOrThrow(id);
        expenseRepository.delete(expense);
    }

    public List<ExpenseResponse> searchByCategory(String category) {
        return expenseRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(ExpenseMapper::toResponse)
                .toList();
    }

    public List<ExpenseResponse> searchByDateRange(LocalDate from, LocalDate to) {
        return expenseRepository.findByExpenseDateBetween(from, to)
                .stream()
                .map(ExpenseMapper::toResponse)
                .toList();
    }

    private Expense findOrThrow(Long id) {
        return expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
    }
}
