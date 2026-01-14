package com.alberto.dev.blog_api.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "authors")
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // Relación: Un autor tiene muchos posts
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Posteo> posts;

    // Constructores
    public Author() {}

    public Author(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters y Setters (Importante para Hibernate)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Posteo> getPosts() { return posts; }
    public void setPosts(List<Posteo> posts) { this.posts = posts; }
}