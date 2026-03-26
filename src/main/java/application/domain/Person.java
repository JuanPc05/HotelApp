package application.domain;

// ORDEN DE CREACIÓN: Comenzamos con Person porque es la clase base
// de la cual heredarán Employee y Guest en nuestro modelo de dominio

public class Person {

    // ATRIBUTOS: Definimos las propiedades según el diagrama UML
    // Todos son private para encapsular el estado interno de la clase

    private int id;
    private String name;
    private String lastName;
    private String email;
    private String password;
    private Boolean state;


    // CONSTRUCTORES: Permiten crear instancias de diferentes formas

    // Constructor vacío: útil para frameworks (JPA, Hibernate)
    // y cuando queremos construir el objeto paso a paso con setters
    public Person() {
    }

    // Constructor con email: usado cuando solo necesitamos
    // identificar a la persona por su correo (ej: búsquedas)
    public Person(String email){
        this.email = email;
    }

    // Constructor completo: inicializa todos los atributos
    // Útil cuando ya tenemos toda la información disponible
    public Person(int id, String name, String lastName, String email, String password, Boolean state) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.state = state;
    }

    // GETTERS Y SETTERS: Implementan el principio de ENCAPSULACIÓN
    // - get: permite LEER el valor sin exponer el atributo directamente
    // - set: permite MODIFICAR el valor de forma controlada
    // Esto protege la integridad de los datos (principio abierto/cerrado)

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Boolean getState() {
        return state;
    }

    public void setState(Boolean state) {
        this.state = state;
    }

    // TO STRING: Convierte el objeto a una representación legible en texto
    // Útil para debugging, logs y visualización del estado del objeto
    // Sin esto, Java mostraría algo como: Person@15db9742


    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", state=" + state +
                '}';
    }


}
