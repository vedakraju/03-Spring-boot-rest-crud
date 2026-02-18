package com.love2code.springBoot.restCRUDDemo.dao;

import com.love2code.springBoot.restCRUDDemo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO{

    EntityManager entityManager;

    @Autowired
    public EmployeeDAOJpaImpl(EntityManager entityManager){
        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findallEmployees() {

        TypedQuery<Employee> result = entityManager.createQuery("from Employee",Employee.class);

        List<Employee> resultList = result.getResultList();

        return resultList;
    }

    @Override
    public Employee findEmployeeByID(int id) {
        Employee emp = entityManager.find(Employee.class,id);
        return emp;
    }

    @Override
    public Employee saveEmployee(Employee employee) {
        Employee emp = entityManager.merge(employee);
        return emp;
    }

    @Override
    public void deleteEmployeeByID(int id) {
        Employee emp = entityManager.find(Employee.class,id);
        entityManager.remove(emp);
    }

}
