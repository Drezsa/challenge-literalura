package br.com.alura.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String idioma;
    private Integer numeroDownloads;

    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false)
    private Autor autor;

    public Livro(){}

    public Livro(String titulo, Autor autor, String idioma, Integer numeroDownloads) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.numeroDownloads = numeroDownloads;
    }

    public String getIdioma() {
        return idioma;
    }

    public Long getId() {
        return id;
    }

    @Override
    public String toString() {
        return """
               Título: %s
               Autor: %s
               Idioma: %s
               Downloads: %d
               """.formatted(titulo, autor.getNome(), idioma, numeroDownloads);
    }
}
