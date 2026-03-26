package application.configuration;

import application.repository.GuestRepository;
import application.service.GuestService;
import application.service.GuestServiceImpl;
import application.userinterface.MenuApp;
import application.view.GuestView;

// CAPA DE CONFIGURACIÓN:
// Se encarga de crear y conectar todas las dependencias de la aplicación
// Aplica el principio de Inversión de Dependencias (SOLID)
// Evita que el Main tenga lógica de construcción de objetos

public class AppConfig {

    // Método que construye toda la aplicación
    public MenuApp createMenuApp() {

        // 1. Repository
        GuestRepository guestRepository = new GuestRepository();

        // 2. Service (depende del repository)
        GuestService guestService = new GuestServiceImpl(guestRepository);

        // 3. View (depende del service)
        GuestView guestView = new GuestView(guestService);

        // 4. Menu (depende de la view)
        MenuApp menuApp = new MenuApp(guestView);

        // Retorna el objeto principal de la app
        return menuApp;
    }
}