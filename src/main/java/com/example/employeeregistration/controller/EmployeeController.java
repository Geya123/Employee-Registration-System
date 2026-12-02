package com.example.employeeregistration.controller;
import com.example.employeeregistration.model.Employee;
import com.example.employeeregistration.service.EmployeeService;
import java.util.List;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/employees")
@CrossOrigin
public class EmployeeController {
 private final EmployeeService service;
 public EmployeeController(EmployeeService service){this.service=service;}
 @PostMapping public String add(@RequestBody Employee e){service.save(e);return "Employee added successfully";}
 @GetMapping public List<Employee> all(){return service.findAll();}
 @GetMapping("/{id}") public Employee one(@PathVariable int id){return service.findById(id);}
 @PutMapping("/{id}") public String update(@PathVariable int id,@RequestBody Employee e){service.update(id,e);return "Employee updated";}
 @DeleteMapping("/{id}") public String delete(@PathVariable int id){service.delete(id);return "Employee deleted";}
}
