package com.bjwa.employee.service;

import com.bjwa.employee.model.Employee;
import com.bjwa.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(String id) {
        return repo.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Employee not found: " + id));
    }

    public Employee create(Employee emp) {
        if (emp.getId() == null || emp.getId().isBlank()) {
            emp.setId(UUID.randomUUID().toString());
        }
        repo.save(emp);
        return emp;
    }

    public Employee update(String id, Employee emp) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Employee not found: " + id);
        }
        emp.setId(id); // do not allow changing ID
        return repo.update(id, emp);
    }

    public void delete(String id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Employee not found: " + id);
        }
        repo.deleteById(id);
    }
}
