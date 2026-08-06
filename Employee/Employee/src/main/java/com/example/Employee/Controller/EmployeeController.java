package com.example.Employee.Controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Employee.Entity.EmpEntity;
import com.example.Employee.Repository.EmpRepository;

import io.swagger.v3.oas.annotations.Operation;

@RestController
public class EmployeeController {

    @Autowired
    private EmpRepository empRepository;// object bananne ke liye kiya
    private final static Logger log = LoggerFactory.getLogger(EmployeeController.class);
   
    // Get all employees
    @GetMapping("/employees")
    @Operation(summary = "Get All Employees", description = "Retrieves the list of all employees from the database.")
    public List<EmpEntity> getEmployee() {
         log.trace("XXXXXXXXXXXXXXXXXXXXXXXXXXXX  TRACE  XXXXXXXXXXXXXXXXXX");
         log.debug("XXXXXXXXXXXXXXXXXXXXXXXXXXXX  DEBUG  XXXXXXXXXXXXXXXXXX");
         log.info("XXXXXXXXXXXXXXXXXXXXXXXXXXXX  INFO  XXXXXXXXXXXXXXXXXX");
         log.warn("XXXXXXXXXXXXXXXXXXXXXXXXXXXX  WARN  XXXXXXXXXXXXXXXXXX");
         log.error("XXXXXXXXXXXXXXXXXXXXXXXXXXXX  ERROR  XXXXXXXXXXXXXXXXXX");
        return empRepository.findAll();
    }

    // Get employee by ID
    @GetMapping("/employees/{id}")
    @Operation(summary = "Get Employee By ID", description = "Retrieves the details of an employee using the employee ID.")
    public Optional<EmpEntity> getEmpById(@PathVariable Integer id) {
        return empRepository.findById(id);
    }

    // Add a new employee
    @PostMapping("/employees")
    @Operation(summary = "Add Employee", description = "Creates a new employee record in the database.")
    public EmpEntity addEmp(@RequestBody EmpEntity emp) {
        return empRepository.save(emp);
    }

    // Delete employee by ID

    @DeleteMapping("/employees/{id}")
    @Operation(summary = "Delete Employee", description = "Deletes an employee record using the employee ID.")
    public String deleteEmployee(@PathVariable Integer id) {
        if (empRepository.existsById(id)) {
            empRepository.deleteById(id);
            return "Employee deleted successfully";
        } else {
            return "Employee not found";
        }
    }

    // Update employee
  @PutMapping("/employees/{id}")
  @Operation(summary = "Update Employee", description = "Updates all details of an existing employee. If the employee does not exist, a new employee record is created.")
public ResponseEntity<Object> updateEmployee(@RequestBody EmpEntity emp,
                                             @PathVariable Integer id) {

    try {

        Optional<EmpEntity> optionalEmp = empRepository.findById(id);

        if (optionalEmp.isPresent()) {

            EmpEntity employee = optionalEmp.get();

            // Created details change nahi honge
            employee.setName(emp.getName());
            employee.setSalary(emp.getSalary());
            employee.setAddress(emp.getAddress());

            employee.setUpdatedBy(emp.getUpdatedBy());
            employee.setUpdatedAt(LocalDateTime.now());

            empRepository.save(employee);

            return ResponseEntity.ok(employee);

        } else {

            // Agar employee exist nahi karta to naya create hoga

            emp.setEmpId(id);
            emp.setCreatedBy(emp.getCreatedBy());
            emp.setCreatedAt(LocalDateTime.now());

            empRepository.save(emp);

            return ResponseEntity.ok(emp);
        }

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
@PatchMapping("/employees/{id}")
@Operation(summary = "Partially Update Employee", description = "Updates one or more specified fields of an existing employee without modifying the remaining fields.")
public ResponseEntity<Object> patchEmployee(@RequestBody EmpEntity emp,
                                            @PathVariable Integer id) {

    try {

        Optional<EmpEntity> optionalEmp = empRepository.findById(id);

        if (optionalEmp.isPresent()) {

            EmpEntity employee = optionalEmp.get();

            if (emp.getName() != null)
                employee.setName(emp.getName());

            if (emp.getAddress() != null)
                employee.setAddress(emp.getAddress());

            if (emp.getSalary() != null)
                employee.setSalary(emp.getSalary());

            employee.setUpdatedBy(emp.getUpdatedBy());
            employee.setUpdatedAt(LocalDateTime.now());

            empRepository.save(employee);

            return ResponseEntity.ok(employee);
        }

        return ResponseEntity.notFound().build();

    } catch (Exception e) {

        return ResponseEntity.badRequest().body(e.getMessage());

    }
}
}