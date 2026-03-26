package application.service;

import application.domain.Employee;
import application.repository.EmployeeRepository;

public interface EmployeeService {
   public Employee createEmployee(Employee employee);

}
