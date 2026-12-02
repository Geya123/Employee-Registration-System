package com.example.employeeregistration.service;
import com.example.employeeregistration.dao.EmployeeDao;
import com.example.employeeregistration.model.Employee;
import java.util.List;
import org.springframework.stereotype.Service;
@Service
public class EmployeeService {
 private final EmployeeDao dao;
 public EmployeeService(EmployeeDao dao){this.dao=dao;}
 public int save(Employee e){return dao.save(e);}
 public List<Employee> findAll(){return dao.findAll();}
 public Employee findById(int id){return dao.findById(id);}
 public int update(int id,Employee e){return dao.update(id,e);}
 public int delete(int id){return dao.delete(id);}
}
