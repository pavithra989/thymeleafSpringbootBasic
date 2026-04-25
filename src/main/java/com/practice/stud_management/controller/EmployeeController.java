package com.practice.stud_management.controller;

import com.practice.stud_management.entity.Employee;
import com.practice.stud_management.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

   //display list of employees
    @GetMapping("/")
    public String viewHomePage(Model model)
    {
        model.addAttribute("listEmployees",employeeService.GetAllEmployees());
        return "index";
    }




}
