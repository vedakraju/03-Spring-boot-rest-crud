package com.love2code.springBoot.restCRUDDemo.rest;

import com.love2code.springBoot.restCRUDDemo.entity.Employee;
import com.love2code.springBoot.restCRUDDemo.service.EmployeeService;
import com.love2code.springBoot.restCRUDDemo.service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

//    EmployeeDAO employeeDAO;
//
//    @Autowired
//    public EmployeeRestController(EmployeeDAO employeeDAO){
//        this.employeeDAO=employeeDAO;
//    }
//
//    @GetMapping("/findAllEmployees")
//    public List<Employee> getAllEmployees(){
//        return employeeDAO.findallEmployees();
//    }

    EmployeeServiceImpl employeeService;

    @Autowired
    public EmployeeRestController(EmployeeServiceImpl employeeService){
        this.employeeService=employeeService;
    }

    @GetMapping("/findAllEmployees")
    public List<Employee> findAllStudents(){
        return employeeService.findAllEmployee();
    }

    //add mapping for GRT /employees/{employeeID}

    @GetMapping("/employees/{employeeID}")
    public Employee findEmployeeByID(@PathVariable int employeeID){
        Employee emp = employeeService.findEmployeeByID(employeeID);
        if(emp == null){
            throw new RuntimeException("Employee Not Found"+employeeID);
        }
        return emp;
    }

    //add mapping for POST /employees - add new employee

    @PostMapping("/employess")
    public  Employee addEmployees(@RequestBody Employee theEmployee){
        //also just in case they pass an id in JSON .... set id to 0
        //this is to force & save of new items .... instead of update
        theEmployee.setId(0);

        Employee emp = employeeService.saveEmployee(theEmployee);
        return emp;
    }

    //add mapping for PUT /employees - update existing employee
    @PutMapping("/employees")
    public Employee updateEmployees(@RequestBody Employee theEmployee){
        Employee dbEmployee = employeeService.saveEmployee(theEmployee);
        return dbEmployee;
    }

    //add mapping for DELETE /employees/{employeeID} - delete employee
    @DeleteMapping("/employees/{employeeID}")
    public void deleteEmployee(@PathVariable int employeeID){
        Employee emp = employeeService.findEmployeeByID(employeeID);
        if(emp == null){
            throw new RuntimeException("Employee ID not found"+employeeID);
        }
        employeeService.deleteEmployeebyID(employeeID);
    }

}
