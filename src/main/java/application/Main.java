package application;

import application.configuration.AppConfig;
import application.userinterface.MenuApp;

public class Main {

    public static void main(String[] args) {

        // Se usa la configuración para crear la app
        AppConfig config = new AppConfig();

        MenuApp menuApp = config.createMenuApp();

        // Ejecutar aplicación
        menuApp.showMainMenu();
    }
}