package application;

import application.repository.GuestRepository;
import application.service.GuestService;
import application.service.GuestServiceImpl;
import application.userinterface.MenuApp;
import application.view.GuestView;

public class Main {

    public static void main(String[] args) {

        // 1. Repository (persistencia)
        GuestRepository guestRepository = new GuestRepository();

        // 2. Service (lógica de negocio)
        GuestService guestService = new GuestServiceImpl(guestRepository);

        // 3. View (interacción con usuario)
        GuestView guestView = new GuestView(guestService);

        // 4. Menú principal (control de flujo)
        MenuApp menuApp = new MenuApp(guestView);

        // 5. Ejecutar aplicación
        menuApp.showMainMenu();
    }
}
