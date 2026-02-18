package com.love2code.springBoot.restCRUDDemo.service;

import com.love2code.springBoot.restCRUDDemo.dao.EmployeeDAO;
import com.love2code.springBoot.restCRUDDemo.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    EmployeeDAO employeeDAO;

    @Autowired
    public EmployeeServiceImpl(EmployeeDAO employeeDAO){
        this.employeeDAO=employeeDAO;
    }

    public List<Employee> findAllEmployee(){
        return employeeDAO.findallEmployees();
    }

    @Override
    public Employee findEmployeeByID(int id) {
        return employeeDAO.findEmployeeByID(id);
    }

    @Override
    @Transactional
    public Employee saveEmployee(Employee employee) {
        return employeeDAO.saveEmployee(employee);
    }

    @Override
    @Transactional
    public void deleteEmployeebyID(int id) {
        employeeDAO.deleteEmployeeByID(id);
    }

}
