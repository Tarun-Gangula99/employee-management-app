package com.employee.repository;

import com.employee.model.Employee;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EmployeeRepository {

    private Map<Long, Employee> employees = new HashMap<>();
    private Long idCounter = 1L;

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    public Employee save(Employee employee) {
        employee.setId(idCounter++);
        employees.put(employee.getId(), employee);
        return employee;
    }

    public Employee findById(Long id) {
        return employees.get(id);
    }

    public void delete(Long id) {
        employees.remove(id);
    }
}
