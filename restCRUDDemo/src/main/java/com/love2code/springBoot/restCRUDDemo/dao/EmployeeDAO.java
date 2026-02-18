package com.love2code.springBoot.restCRUDDemo.dao;

import com.love2code.springBoot.restCRUDDemo.entity.Employee;

import java.util.List;

public interface EmployeeDAO {
    List<Employee> findallEmployees();

    public Employee findEmployeeByID(int id);

    public Employee saveEmployee(Employee employee);

    public void deleteEmployeeByID(int id);

}
