package com.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.exam.entity.Employee;
import com.exam.service.EmployeeService;

@Controller
public class EmpController {

    @Autowired
    private EmployeeService employeeService;

    // Home page (landing page)
    @GetMapping("/")
    public String home() {
        return "home"; // renders home.html
    }

    // Show employee list
    @GetMapping("/employees")
    public String employees(Model model) {
        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employees"; // renders employees.html
    }

    // Show form to add employee
    @GetMapping("/AddEmp")
    public String addEmployeeForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "AddEmp";
    }
    
    // Show form to edit an employee
    @GetMapping("/editEmp/{id}")
    public String editEmployeeForm(@PathVariable Long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        if (employee != null) {
            model.addAttribute("employee", employee);
            return "AddEmp"; // reuse the same form
        } else {
            return "redirect:/employees"; // if employee not found, redirect
        }
    }

    // Handle form submission (add or update)
    @PostMapping("/saveEmp")
    public String saveEmployee(@ModelAttribute Employee employee) {
        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    // Delete employee
    @GetMapping("/deleteEmp/{id}")
    public String deleteEmployee(@PathVariable("id") Long id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}
