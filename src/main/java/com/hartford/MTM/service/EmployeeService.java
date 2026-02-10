package com.hartford.MTM.service;

import com.hartford.MTM.entity.Employee;
import com.hartford.MTM.entity.Project;
import com.hartford.MTM.repository.EmployeeRepository;
import com.hartford.MTM.repository.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private  final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public void saveEmployee(Employee empObj) {
        employeeRepository.save(empObj);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
