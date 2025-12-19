package com.example.expense.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.expense.model.Expense;

@Service
public class ExpenseService {
	 private final BalanceService balanceService;

	    public ExpenseService(BalanceService balanceService) {
	        this.balanceService = balanceService;
	    }

	    public void addExpense(Expense expense) {

	        double totalAmount = expense.getAmount();
	        String paidBy = expense.getPaidBy().getId();
	        Map<String, Double> splits = expense.getSplitDetails();

	        for (Map.Entry<String, Double> entry : splits.entrySet()) {
	            String userId = entry.getKey();
	            double share = entry.getValue();

	            if (!userId.equals(paidBy)) {
	                balanceService.addBalance(userId, paidBy, share);
	            }
	        }
	    }

}
