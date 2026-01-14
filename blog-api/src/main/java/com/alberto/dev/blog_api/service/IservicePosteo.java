package com.alberto.dev.blog_api.service;

import com.alberto.dev.blog_api.model.Posteo;
import java.util.List;

public interface IservicePosteo {
    List<Posteo> findAll();
    Posteo findById(Long id);
    void save(Posteo posteo); // Guardará posteo y author gracias al CascadeType
    void delete(Long id);
}