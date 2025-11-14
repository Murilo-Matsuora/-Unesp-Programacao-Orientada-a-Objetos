package br.unesp.rc.librarysystem2.model;

/**
 *
 * @author aluno
 */
public class Client {
    private String name;
    private String cpf;
    private String email;
    private String phoneNumber;

    public Client() {
    }

    public Client(String name, String cpf, String email, String phoneNumber) {
        this.name = name;
        this.cpf = cpf;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return name + " (CPF: " + cpf + ")";
    }
    
    
}