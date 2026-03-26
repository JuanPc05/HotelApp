package application.view;

import application.domain.Guest;
import application.service.GuestService;

import java.util.Scanner;

// CAPA DE VISTA (VIEW):
// Se encarga de la interacción con el usuario (entrada y salida de datos)
// Aquí se muestran mensajes y se capturan datos desde consola
// NO contiene lógica de negocio (eso pertenece al Service)

public class GuestView {

    // Scanner: permite leer datos desde la consola (entrada del usuario)
    private Scanner sc = new Scanner(System.in);

    // Dependencia hacia el Service
    // La vista usa el Service para ejecutar acciones del sistema
    private final GuestService guestService;

    // Constructor: solo necesita el Service
    // Ya NO recibe un Guest porque la vista lo crea internamente
    public GuestView(GuestService guestService) {
        this.guestService = guestService;
    }

    public Guest createGuest(){

        // CREATE (Vista):
        // Se encarga de pedir los datos al usuario y construir el objeto Guest
        // NO guarda directamente en base de datos (eso lo hace el Service)

        Guest guest = new Guest();

        System.out.println("Ingrese el id del Huesped");
        int id = sc.nextInt();
        sc.nextLine(); // limpiar buffer
        guest.setId(id);

        System.out.println("Ingrese el nombre del Huesped");
        String name = sc.nextLine();
        guest.setName(name);

        System.out.println("Ingrese el apellido");
        String lastName = sc.nextLine();
        guest.setLastName(lastName);

        System.out.println("Ingrese el email");
        String email = sc.nextLine();
        guest.setEmail(email);

        System.out.println("Ingrese el password ");
        String password = sc.nextLine();
        guest.setPassword(password);

        System.out.println("Estado Huesped ");
        boolean state = sc.nextBoolean();
        guest.setState(state);

        sc.nextLine(); // limpiar buffer después de boolean

        System.out.println("Origen");
        String origin = sc.nextLine();
        guest.setOrigin(origin);

        System.out.println("Tipo de Huesped");
        String guestType = sc.nextLine();
        guest.setGuestType(guestType);

        // Retorna el objeto con los datos capturados
        return guest;
    }
}
