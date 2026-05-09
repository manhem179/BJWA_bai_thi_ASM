package com.bjwa.employee.repository;

import com.bjwa.employee.model.Employee;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EmployeeRepository {
    private final Map<String, Employee> store = new ConcurrentHashMap<>();

    @PostConstruct
    private void initSample() {
        Employee e1 = new Employee("1", "Nguyen Van A", "a@example.com", "Hanoi");
        Employee e2 = new Employee("2", "Tran Thi B", "b@example.com", "HCM");
        store.put(e1.getId(), e1);
        store.put(e2.getId(), e2);
    }

    public List<Employee> findAll() {
        return new ArrayList<>(store.values());
    }

    public Optional<Employee> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public Employee save(Employee emp) {
        store.put(emp.getId(), emp);
        return emp;
    }

    public Employee update(String id, Employee emp) {
        Employee existing = store.get(id);
        if (existing == null) {
            return null;
        }
        existing.setName(emp.getName());
        existing.setEmail(emp.getEmail());
        existing.setLocation(emp.getLocation());
        return existing;
    }

    public void deleteById(String id) {
        store.remove(id);
    }

    public boolean existsById(String id) {
        return store.containsKey(id);
    }
}
