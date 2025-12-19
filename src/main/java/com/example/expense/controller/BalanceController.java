package com.example.expense.controller;


import org.springframework.web.bind.annotation.*;

import com.example.expense.service.BalanceService;

import java.util.Map;

@RestController
@RequestMapping("/balances")
public class BalanceController {

    private final BalanceService balanceService;

    public BalanceController(BalanceService balanceService) {
        this.balanceService = balanceService;
    }

    @GetMapping("/{userId}")
    public Map<String, Double> getBalances(@PathVariable String userId) {
        return balanceService.getBalances(userId);
    }
    @PostMapping("/settle")
    public String settle(
            @RequestParam String fromUser,
            @RequestParam String toUser) {

        return balanceService.settleBalance(fromUser, toUser);
    }
}

