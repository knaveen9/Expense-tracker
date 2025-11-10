package com.example.expensetracker.service;

import com.example.expensetracker.dto.ExpenseRequest;
import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ExpenseServiceTest {

    @Test
    void createExpense_savesAndReturnsResponse() {
        ExpenseRepository repository = mock(ExpenseRepository.class);
        ExpenseService service = new ExpenseService(repository);

        ExpenseRequest request = new ExpenseRequest();
        request.setDescription("Lunch");
        request.setAmount(new BigDecimal("12.50"));
        request.setCategory("FOOD");
        request.setExpenseDate(LocalDate.now());

        when(repository.save(any(Expense.class))).thenAnswer(invocation -> {
            Expense e = invocation.getArgument(0);
            e.setId(1L);
            return e;
        });

        var response = service.createExpense(request);

        ArgumentCaptor<Expense> captor = ArgumentCaptor.forClass(Expense.class);
        verify(repository).save(captor.capture());

        assertThat(captor.getValue().getDescription()).isEqualTo("Lunch");
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getCategory()).isEqualTo("FOOD");
    }
}
