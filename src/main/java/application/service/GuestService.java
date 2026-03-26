package application.service;

import application.domain.Guest;

import java.util.Optional;

// CAPA DE SERVICIO - INTERFAZ (Contrato de operaciones)
// Define QUÉ operaciones están disponibles, pero NO cómo se implementan
// En DDD, los servicios orquestan la lógica de negocio y coordinan
// las interacciones entre el dominio y los repositorios
//
// Beneficios de usar interfaces:
// - Permite múltiples implementaciones (GuestServiceImpl, MockGuestService, etc.)
// - Facilita el testing con mocks
// - Cumple con el principio de Inversión de Dependencias (SOLID)

public interface GuestService {

    // CREATE: Registra un nuevo huésped en el sistema
    // Parámetro: guest - objeto Guest con los datos a persistir
    // Retorna: el Guest creado (idealmente con ID asignado)
    public Guest createGuest(Guest guest);

    // UPDATE: Actualiza la información de un huésped existente
    // Parámetro: guest - objeto Guest con los datos modificados
    // Retorna: el Guest actualizado
    // Nota: normalmente se valida que el guest exista antes de actualizar
    public Guest updateGuest(Guest guest);

    // GET BY ID: Busca un huésped por su identificador único
    // Parámetro: id - identificador del huésped
    // Retorna: Optional<Guest> - puede contener el Guest si existe, o estar vacío
    // Optional evita NullPointerException y obliga a manejar la ausencia de datos
    public Optional<Guest> getGuestById(int id);

}
