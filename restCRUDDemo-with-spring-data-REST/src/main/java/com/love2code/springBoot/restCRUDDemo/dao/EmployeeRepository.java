package com.love2code.springBoot.restCRUDDemo.dao;

import com.love2code.springBoot.restCRUDDemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//@RepositoryRestResource(path = "members") // http://localhost:8080/members instead of http://localhost:8080/employees
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    //that's it .... no need to write any code LOL!
}
