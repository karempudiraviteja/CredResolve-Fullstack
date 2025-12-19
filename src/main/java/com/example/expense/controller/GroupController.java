package com.example.expense.controller;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.expense.model.Group;
import com.example.expense.model.User;
import com.example.expense.service.GroupService;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController {
	
    @Autowired
    private final GroupService groupService;

    public GroupController(GroupService groupService) {
        this.groupService = groupService;
    }

    @PostMapping
    public Group createGroup(@RequestParam String id,
                             @RequestParam String name,
                             @RequestBody List<User> users) {
        return groupService.createGroup(id, name, users);
    }
    @GetMapping
    public Group getGroups(@RequestParam String id) {
    	return groupService.getGroup(id);
    	
    }
}
