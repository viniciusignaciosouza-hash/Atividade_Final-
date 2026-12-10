package model;

public class Livro {
    public int id;
    public String titulo;
    public String autor;
    public String isbn;
    public int quantidadeDisponivel;

    public Livro() {
    }

    public Livro(String titulo, String autor, String isbn, int quantidadeDisponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }
}