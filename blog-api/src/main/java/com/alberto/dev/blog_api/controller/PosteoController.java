package com.alberto.dev.blog_api.controller;

import com.alberto.dev.blog_api.model.Posteo;
import com.alberto.dev.blog_api.service.IservicePosteo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posteos") // Buena práctica poner la ruta base aquí
public class PosteoController {

    private final IservicePosteo posteoService;

    @Autowired
    public PosteoController(IservicePosteo posteoService) {
        this.posteoService = posteoService;
    }

    @GetMapping
    public List<Posteo> getPosteos() {
        return posteoService.findAll();
    }

    @GetMapping("/{id}")
    public Posteo getPosteo(@PathVariable Long id) {
        return posteoService.findById(id);
    }

    @PostMapping("/crear")
    // Importante: El JSON ahora debe traer el objeto Author anidado
    public String createPosteo(@RequestBody Posteo posteo) {
        posteoService.save(posteo);
        return "Posteo creado con ID: " + posteo.getId();
    }

    @DeleteMapping("/{id}")
    public String deletePosteo(@PathVariable Long id) {
        posteoService.delete(id);
        return "Posteo eliminado";
    }
}