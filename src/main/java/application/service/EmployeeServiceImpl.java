package application.service;

import application.domain.Employee;
import application.repository.EmployeeRepository;

import java.util.Scanner;

public class EmployeeServiceImpl implements EmployeeService {

    Scanner sc = new Scanner(System.in);

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(Employee employee) {

        if(employee.getName() == null || employee.getName().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }

        employeeRepository.createEmployee(employee);
        return employee;
    }
}
