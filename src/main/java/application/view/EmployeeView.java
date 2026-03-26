package application.view;

// En las vistas es donde ponemos las interacciones con el usuario, aquellos mensajes que queremos mostrar al usuario

import application.domain.Employee;
import application.service.EmployeeService;

import java.util.Scanner;


public class EmployeeView {
    private EmployeeService employeeService;

    //también aquí ponemos del scanner, para extraer información del usuario
    private Scanner sc = new Scanner(System.in);

    public EmployeeView(EmployeeService employeeService) {

    }

    public void setEmployeeService(EmployeeService employeeService) {

        this.employeeService = employeeService;

    }

    public Employee createEmployee(Employee employee) {
        System.out.println("Ingrese el id del empleado");
        int id = sc.nextInt();
        sc.nextLine();
        employee.setId(id);
        System.out.println("Ingrese el nombre del Huesped");
        String name = sc.nextLine();
        employee.setName(name);
        System.out.println("INgrese el apellido");
        String lastName = sc.nextLine();
        employee.setLastName(lastName);
        System.out.println("ingrese el email");
        String email = sc.nextLine();
        employee.setEmail(email);
        System.out.println("Ingrese el password ");
        String password = sc.nextLine();
        employee.setPassword(password);
        System.out.println("Estado Huesped ");
        boolean state = sc.nextBoolean();
        employee.setState(state);
        System.out.println("Posicion");
        String position = sc.nextLine();
        employee.setPosition(position);
        System.out.println("Tipo de Huesped");
        double salary = sc.nextDouble();
        employee.setSalary(salary);

        return employee;
    }
}
