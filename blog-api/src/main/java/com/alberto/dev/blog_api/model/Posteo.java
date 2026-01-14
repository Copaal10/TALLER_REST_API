package com.alberto.dev.blog_api.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posteos") // Nombre de la tabla en BD
public class Posteo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    // RELACIÓN MUCHOS A UNO (Muchos posteos tienen un autor)
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    // RELACIÓN UNO A MUCHOS (Un posteo tiene muchos comentarios)
    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments = new ArrayList<>();

    // Constructor vacío (Obligatorio para JPA)
    public Posteo() {}

    // Constructor con parámetros
    public Posteo(Long id, String titulo, Author author) {
        this.id = id;
        this.titulo = titulo;
        this.author = author;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }

    public List<Comment> getComments() { return comments; }
    public void setComments(List<Comment> comments) { this.comments = comments; }

    // Método helper para agregar comentarios fácilmente
    public void addComment(Comment comment) {
        comments.add(comment);
        comment.setPost(this);
    }
}