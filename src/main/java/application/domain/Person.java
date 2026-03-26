package application.domain;

import java.util.List;
// La primera clase que vamos a crear Persona, por que de esta dependen empleado y huesped

public class Person {

    // lo primero es agregar los atributos segun el UML

    private int id;
    private String name;
    private String lastName;
    private String email;
    private String password;
    private Boolean state;


    // Constructors

    //constructores son dos: uno vacio,
    // y el otro con los parametros

    public Person() {
    }

    public Person(String email){
        this.email = email;
    }

    public Person(int id, String name, String lastName, String email, String password, Boolean state) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
        this.state = state;
    }

    // Getters and Setters: se utilizan para cumplir el principio de abierto cerrado
    // permitiendo acceder a los valores con get o modificandolos con set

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

    //to string: funciona para entender el objeto y que java lo muestre de manera legible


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
