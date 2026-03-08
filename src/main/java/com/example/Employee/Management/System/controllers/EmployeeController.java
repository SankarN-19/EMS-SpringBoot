package com.example.Employee.Management.System.controllers;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Employee.Management.System.models.Employee;
import com.example.Employee.Management.System.services.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // Health Check
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "API is working well");
        response.put("data", "OK");
        return ResponseEntity.ok(response);
    }

    // Add Employee
    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> createEmployee(@Valid @RequestBody Employee employee) {
        Employee savedEmployee = employeeService.createEmployee(employee);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employee created successfully");
        response.put("data", savedEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    //Add multiple employees at once - temporary api for testing
    @PostMapping("/add-multiple")
    public ResponseEntity<Map<String, Object>> createMultipleEmployees(
            @Valid @RequestBody List<Employee> employees) {
        List<Employee> savedEmployees = employeeService.createEmployees(employees);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employees created successfully");
        response.put("count", savedEmployees.size());
        response.put("data", savedEmployees);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Employees
    @GetMapping("/all")
    public ResponseEntity<Map<String, Object>> getAllEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        Pageable pageable = PageRequest.of(page, size,
                Sort.by(direction.equals("desc") ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy));
        Page<Employee> employees = employeeService.getAllEmployees(pageable);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employees fetched successfully");
        response.put("data", employees);

        return ResponseEntity.ok(response);
    }

    // Get Employee By Id
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable Long id) {
        Employee employee = employeeService.getEmployeeById(id);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employee fetched successfully");
        response.put("data", employee);

        return ResponseEntity.ok(response);
    }

    // Update Employee
    @PutMapping("/update/{id}")
    public ResponseEntity<Map<String, Object>> updateEmployee(
            @PathVariable Long id,
            @Valid @RequestBody Employee employee) {

        Employee updatedEmployee = employeeService.updateEmployee(id, employee);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employee updated successfully");
        response.put("data", updatedEmployee);

        return ResponseEntity.ok(response);
    }

    // Delete Employee
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Employee deleted successfully");
        response.put("data", null);

        return ResponseEntity.ok(response);
    }
}