package application.repository;

import application.domain.Guest;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// CAPA DE REPOSITORIO (DDD): Responsable de la persistencia de datos
// Actúa como intermediario entre el dominio (Guest) y la infraestructura
// En este caso, usamos una lista en memoria para simular una base de datos

public class GuestRepository {

    // Simulación de base de datos en memoria
    private final List<Guest> guests = new ArrayList<>();


    // CREATE: Guarda un nuevo Guest en la "base de datos"
    public Guest createGuest(Guest guest){
        guests.add(guest);
        return guest;
    }


    // READ: Busca un Guest por su id
    // Retorna Optional para manejar el caso donde no exista
    // READ: Busca un Guest por su id
    // Retorna Optional para manejar el caso donde no exista
    public Optional<Guest> getGuestById(int id){

        return guests.stream()
                // stream(): convierte la lista en un flujo de datos (stream)
                // Esto permite aplicar operaciones funcionales como filter, map, etc.

                .filter(g -> g.getId() == id)
                // filter(): recorre cada elemento del stream y aplica una condición
                // En este caso, compara el id de cada Guest con el id recibido
                // Solo los elementos que cumplen la condición continúan en el flujo

                .findFirst();
        // findFirst(): devuelve el primer elemento que cumple la condición
        // Retorna un Optional porque puede que no encuentre ningún resultado
    }


    // UPDATE: Reemplaza el Guest existente
// NO valida si existe (eso es responsabilidad del Service)
    public Guest updateGuest(Guest guest){

        for (int i = 0; i < guests.size(); i++) {
            // size(): retorna la cantidad de elementos en la lista
            // Se usa para recorrer todos los registros almacenados

            if (guests.get(i).getId() == guest.getId()) {
                // Se compara el id del objeto actual con el id del Guest recibido

                guests.set(i, guest);
                // set(): reemplaza el elemento en la posición indicada (i)
                // Simula un UPDATE en una base de datos

                return guest;
            }
        }

        return guest;
    }
}