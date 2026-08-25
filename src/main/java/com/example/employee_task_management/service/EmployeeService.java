package com.example.employee_task_management.service;

import com.example.employee_task_management.entity.Employee;
import com.example.employee_task_management.exception.EmployeeNotFoundException;
import com.example.employee_task_management.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    public Employee getEmployeeById(Long id){
        return employeeRepository.findById(id).orElseThrow(() ->
                new EmployeeNotFoundException(
                        "Employee with id " + id + " not found"
                ));
    }
    public Employee updateEmployee(Long id, Employee updatedEmployee)
    {
        Employee existingEmployee=employeeRepository.findById(id).orElseThrow(()-> new RuntimeException("Employee not found"));
        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setRole(updatedEmployee.getRole());

        return employeeRepository.save(existingEmployee);
    }
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

}
