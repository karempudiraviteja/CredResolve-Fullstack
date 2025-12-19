package com.example.expense.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.expense.model.Group;
import com.example.expense.model.User;

@Service
public class GroupService {

	 private final Map<String, Group> groups = new HashMap<>();

	    public Group createGroup(String id, String name, List<User> members) {
	        Group group = new Group(id, name, members);
	        groups.put(id, group);
	        return group;
	    }

	    public Group getGroup(String id) {
	        return groups.get(id);
	    }
}
