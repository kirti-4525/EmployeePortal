package com.exam.service;

import com.exam.entity.Employee;
import java.util.List;

public interface EmployeeService {

    List<Employee> getAllEmployees();

    Employee saveEmployee(Employee employee);

    void deleteEmployee(Long id);

    Employee getEmployeeById(Long id); // optional, useful if you want edit functionality later
}
