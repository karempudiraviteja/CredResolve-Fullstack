package com.example.expense.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
@Service
public class BalanceService {
	private final Map<String, Map<String, Double>> balances = new HashMap<>();

    public void addBalance(String fromUser, String toUser, double amount) {
        balances.putIfAbsent(fromUser, new HashMap<>());
        balances.get(fromUser).put(
                toUser,
                balances.get(fromUser).getOrDefault(toUser, 0.0) + amount
        );
    }

    public Map<String, Double> getBalances(String userId) {
        return balances.getOrDefault(userId, new HashMap<>());
    }


    public String settleBalance(String fromUser, String toUser) {

        if (!balances.containsKey(fromUser) ||
            !balances.get(fromUser).containsKey(toUser)) {
            return "No pending balance to settle";
        }

        double amount = balances.get(fromUser).get(toUser);

        // remove the due
        balances.get(fromUser).remove(toUser);

        // clean up empty map
        if (balances.get(fromUser).isEmpty()) {
            balances.remove(fromUser);
        }

        return "Settled ₹" + amount + " from " + fromUser + " to " + toUser;
    }

}
