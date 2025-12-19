package com.example.expense.model;

import java.util.Map;

public class Expense {
	private String id;
    private String groupId;
    private double amount;
    private User paidBy;
    private SplitType splitType;
    private Map<String, Double> splitDetails;

    public Expense() {}

    public String getId() { return id; }
    public String getGroupId() { return groupId; }
    public double getAmount() { return amount; }
    public User getPaidBy() { return paidBy; }
    public SplitType getSplitType() { return splitType; }
    public Map<String, Double> getSplitDetails() { return splitDetails; }

}
