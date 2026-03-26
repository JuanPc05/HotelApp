package application.service;

import application.domain.Guest;
import application.repository.GuestRepository;
import java.util.Optional;

public class GuestServiceImpl implements GuestService {

    // Dependencia hacia el repositorio
    // El Service usa el Repository para acceder a los datos
    private final GuestRepository guestRepository;

    public GuestServiceImpl(GuestRepository guestRepository){
        this.guestRepository= guestRepository;
    }

    @Override
    public Guest createGuest(Guest guest) {

        // CREATE:
        // El Service delega la persistencia al Repository
        // Aquí podrían agregarse validaciones de negocio antes de guardar
        // (ej: validar email, estado, datos obligatorios, etc.)

        return guestRepository.createGuest(guest);
    }

    @Override
    public Guest updateGuest(Guest guest) {

        // UPDATE:
        // El Service se encarga de aplicar reglas de negocio antes de actualizar

        // 1. Validar que el objeto no sea nulo
        // Evita errores en ejecución (NullPointerException)
        if (guest == null) {
            throw new IllegalArgumentException("El huésped no puede ser null");
        }

        // 2. Buscar si existe en el repositorio usando el id
        // Se obtiene un Optional porque el Guest puede o no existir
        Optional<Guest> existingGuest = guestRepository.getGuestById(guest.getId());

        // 3. Validar si existe
        // isEmpty(): verifica si el Optional NO contiene valor
        // Si está vacío, significa que no se encontró el Guest
        if (existingGuest.isEmpty()) {
            throw new RuntimeException("No existe huésped con id: " + guest.getId());
        }

        // 4. Si existe, se delega la actualización al Repository
        // El Repository NO valida reglas de negocio, solo actualiza los datos
        return guestRepository.updateGuest(guest);
    }

    @Override
    public Optional<Guest> getGuestById(int id) {

        // GET BY ID:
        // El Service delega la búsqueda al Repository

        // Se retorna un Optional<Guest>:
        // - Si existe → contiene el objeto
        // - Si no existe → Optional vacío
        // Esto obliga a quien use el método a manejar ambos casos

        return guestRepository.getGuestById(id);
    }
}
