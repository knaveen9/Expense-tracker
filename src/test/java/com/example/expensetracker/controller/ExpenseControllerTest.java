package com.example.expensetracker.controller;

import com.example.expensetracker.dto.ExpenseResponse;
import com.example.expensetracker.service.ExpenseService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ExpenseControllerTest {

    @Test
    void getAll_returnsListOfExpenses() throws Exception {
        ExpenseService service = mock(ExpenseService.class);
        ExpenseController controller = new ExpenseController(service);

        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        ExpenseResponse response = ExpenseResponse.builder()
                .id(1L)
                .description("Test")
                .amount(new BigDecimal("10.00"))
                .category("TEST")
                .expenseDate(LocalDate.now())
                .createdAt(LocalDateTime.now())
                .build();

        when(service.getAllExpenses()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/expenses")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].description").value("Test"));

        verify(service, times(1)).getAllExpenses();
    }
}
