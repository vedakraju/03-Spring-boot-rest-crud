package com.love2code.springBoot.restCRUDDemo.service;

import com.love2code.springBoot.restCRUDDemo.entity.Employee;

import java.util.List;

public interface EmployeeService {
    public List<Employee> findAllEmployee();
    public Employee findEmployeeByID(int id);
    public Employee saveEmployee(Employee employee);
    public void deleteEmployeebyID(int id);
}
