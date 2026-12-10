package model;

public class Usuario {
    public int id;
    public String nome;
    public String matricula;
    public String email;

    public Usuario() {
    }

    public Usuario(String nome, String matricula, String email) {
        this.nome = nome;
        this.matricula = matricula;
        this.email = email;
    }
}