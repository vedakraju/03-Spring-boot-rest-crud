package com.love2code.springBoot.restCRUDDemo.service;

import com.love2code.springBoot.restCRUDDemo.dao.EmployeeRepository;
import com.love2code.springBoot.restCRUDDemo.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository =employeeRepository;
    }

    public List<Employee> findAllEmployee(){
        return employeeRepository.findAll();
    }

    @Override
    public Employee findEmployeeByID(int id) {
        Optional<Employee> result = employeeRepository.findById(id);
        Employee theEmployee = null;
        if(result.isPresent()){
            theEmployee=result.get();
        }
        else{
            //we didn't find the employee
            throw new RuntimeException("Did not find employee id - "+id);
        }
        return theEmployee;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployeebyID(int id) {
        employeeRepository.deleteById(id);
    }

}
