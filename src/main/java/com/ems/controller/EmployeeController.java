package com.ems.controller;

import com.ems.model.Employee;
import com.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    // GET all employees
    @GetMapping
    public List<Employee> getAll() {
        return service.getAllEmployees();
    }

    // GET employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - add new employee
    @PostMapping
    public Employee create(@RequestBody Employee emp) {
        return service.addEmployee(emp);
    }

    // PUT - update employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee emp) {
        try {
            return ResponseEntity.ok(service.updateEmployee(id, emp));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.deleteEmployee(id);
        return ResponseEntity.ok("Employee deleted successfully.");
    }

    // GET - search employees
    @GetMapping("/search")
    public List<Employee> search(@RequestParam String keyword) {
        return service.search(keyword);
    }

    // GET - filter by department
    @GetMapping("/filter")
    public List<Employee> filter(@RequestParam String department) {
        return service.filterByDepartment(department);
    }

    // GET - dashboard stats
    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return service.getDashboardStats();
    }
}
