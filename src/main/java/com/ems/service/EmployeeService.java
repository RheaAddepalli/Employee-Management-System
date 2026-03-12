package com.ems.service;

import com.ems.model.Employee;
import com.ems.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    // GET ALL
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    // GET BY ID
    public Optional<Employee> getById(Long id) {
        return repo.findById(id);
    }

    // ADD EMPLOYEE
    public Employee addEmployee(Employee emp) {
        return repo.save(emp);
    }

    // UPDATE EMPLOYEE
    public Employee updateEmployee(Long id, Employee updated) {
        return repo.findById(id).map(emp -> {
            emp.setName(updated.getName());
            emp.setEmail(updated.getEmail());
            emp.setDepartment(updated.getDepartment());
            emp.setRole(updated.getRole());
            emp.setSalary(updated.getSalary());
            emp.setJoinDate(updated.getJoinDate());
            emp.setStatus(updated.getStatus());
            return repo.save(emp);
        }).orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    // DELETE EMPLOYEE
    public void deleteEmployee(Long id) {
        repo.deleteById(id);
    }

    // SEARCH
    public List<Employee> search(String keyword) {
        return repo.searchByKeyword(keyword);
    }

    // FILTER BY DEPARTMENT
    public List<Employee> filterByDepartment(String dept) {
        return repo.findByDepartment(dept);
    }

    // DASHBOARD STATS
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long total = repo.count();
        long active = repo.findByStatus("ACTIVE").size();
        long inactive = repo.findByStatus("INACTIVE").size();

        stats.put("totalEmployees", total);
        stats.put("activeEmployees", active);
        stats.put("inactiveEmployees", inactive);

        // Dept count
        Map<String, Long> deptCount = new LinkedHashMap<>();
        for (Object[] row : repo.countByDepartment()) {
            deptCount.put((String) row[0], (Long) row[1]);
        }
        stats.put("departmentCount", deptCount);

        // Avg salary per dept
        Map<String, Double> avgSalary = new LinkedHashMap<>();
        for (Object[] row : repo.avgSalaryByDepartment()) {
            avgSalary.put((String) row[0], Math.round((Double) row[1] * 100.0) / 100.0);
        }
        stats.put("avgSalaryByDept", avgSalary);

        return stats;
    }
}
