package application.repository;

import application.domain.Employee;

public class EmployeeRepository {
    // La clase repository se utiliza para conectar la informacion con la base de datos

    //la funcion crear empleado recibe como parametro la clase empleado y automaticamente llama al constructor de la clase
    public Employee createEmployee(Employee employee) {
        return employee;
    }
}
