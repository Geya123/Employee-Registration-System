package com.example.employeeregistration.dao;
import com.example.employeeregistration.model.Employee;
import java.util.List;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
@Repository
public class EmployeeDao {
 private final JdbcTemplate jdbc;
 public EmployeeDao(JdbcTemplate jdbc){this.jdbc=jdbc;}
 private final RowMapper<Employee> mapper=(rs,n)->new Employee(rs.getInt("id"),rs.getString("name"),rs.getString("email"),rs.getString("department"),rs.getDouble("salary"));
 public int save(Employee e){return jdbc.update("INSERT INTO employees(name,email,department,salary) VALUES(?,?,?,?)",e.getName(),e.getEmail(),e.getDepartment(),e.getSalary());}
 public List<Employee> findAll(){return jdbc.query("SELECT * FROM employees",mapper);}
 public Employee findById(int id){return jdbc.query("SELECT * FROM employees WHERE id=?",mapper,id).stream().findFirst().orElse(null);}
 public int update(int id,Employee e){return jdbc.update("UPDATE employees SET name=?,email=?,department=?,salary=? WHERE id=?",e.getName(),e.getEmail(),e.getDepartment(),e.getSalary(),id);}
 public int delete(int id){return jdbc.update("DELETE FROM employees WHERE id=?",id);}
}
