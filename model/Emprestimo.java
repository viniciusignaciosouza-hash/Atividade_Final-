package model;

import java.time.LocalDate;

public class Emprestimo {
    public int id;
    public Usuario usuario;
    public Livro livro;
    public LocalDate dataEmprestimo;
    public LocalDate dataDevolucaoPrevista;
    public LocalDate dataDevolucaoReal;

    public Emprestimo() {
    }

    public Emprestimo(Usuario usuario, Livro livro, LocalDate dataEmprestimo, LocalDate dataDevolucaoPrevista) {
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }
}
