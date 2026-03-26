package application.domain;

// HERENCIA: Guest extiende de Person (relación "es un")
// Un huésped ES UNA persona con atributos adicionales específicos
// Esto permite reutilizar código y mantener la jerarquía del dominio

public class Guest extends Person {

    // ATRIBUTOS ESPECÍFICOS: Propiedades que solo aplican a Guest
    // No están en Person porque no todos los Person son Guest

    private String origin;      // País o ciudad de procedencia del huésped
    private String guestType;   // Tipo de huésped (ej: VIP, regular, corporativo)

    // CONSTRUCTOR VACÍO: Llama al constructor vacío de Person con super()
    // Importante: siempre se debe invocar primero el constructor del padre

    public Guest() {
        super();
    }

    // CONSTRUCTOR COMPLETO: Inicializa atributos heredados Y propios
    // super(...) - pasa los 6 atributos de Person al constructor padre
    // this.origin y this.guestType - inicializa los atributos exclusivos de Guest

    public Guest(int id, String name, String lastName, String email, String password, Boolean state, String origin, String guestType) {
        super(id, name, lastName, email, password, state);
        this.origin = origin;
        this.guestType = guestType;
    }

    // GETTERS Y SETTERS: Solo para los atributos PROPIOS de Guest
    // Los getters/setters de Person ya están disponibles por herencia
    // (getName(), setEmail(), etc. se heredan automáticamente)

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getGuestType() {
        return guestType;
    }

    public void setGuestType(String guestType) {
        this.guestType = guestType;
    }

    // TO STRING OVERRIDE: Reemplaza el toString() de Person
    // super.toString() - llama al toString() del padre para obtener los datos heredados
    // Luego concatenamos los atributos propios de Guest
    // Resultado: muestra TODOS los datos (heredados + propios) en una sola cadena

    @Override
    public String toString() {
        return super.toString() + " Guest{" +
                "origin='" + origin + '\'' +
                ", guestType='" + guestType + '\'' +
                '}';
    }
}
