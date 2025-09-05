package domain;

import service.BankAccountService;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;


public class Customer {
    private String name;
    private String lastname;
    private String dni;  // unico
    private String email;

    public Customer() {
    }

    public Customer(String name, String lastname, String dni, String email) {
        this.name = name;
        this.lastname = lastname;
        this.dni = dni;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", lastname='" + lastname + '\'' +
                ", dni='" + dni + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public void setLastName(String lastname) {
    }

    public  void addAccount(BankAccountService account) {
    }
}

