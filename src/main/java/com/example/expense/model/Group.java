package com.example.expense.model;

import java.util.List;

public class Group {
	  private String id;
	    private String name;
	    private List<User> members;

	    public Group() {}

	    public Group(String id, String name, List<User> members) {
	        this.id = id;
	        this.name = name;
	        this.members = members;
	    }

	    public String getId() { return id; }
	    public String getName() { return name; }
	    public List<User> getMembers() { return members; }

}
