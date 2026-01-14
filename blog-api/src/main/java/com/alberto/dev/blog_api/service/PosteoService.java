package com.alberto.dev.blog_api.service;

import com.alberto.dev.blog_api.model.Posteo;
import com.alberto.dev.blog_api.repository.IposteoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PosteoService implements IservicePosteo {

    private final IposteoRepository posteoRepository;

    @Autowired
    public PosteoService(IposteoRepository posteoRepository) {
        this.posteoRepository = posteoRepository;
    }

    @Override
    public List<Posteo> findAll() {
        return posteoRepository.findAll();
    }

    @Override
    public Posteo findById(Long id) {
        return posteoRepository.findById(id).orElse(null);
    }

    @Override
    public void save(Posteo posteo) {
        posteoRepository.save(posteo);
    }

    @Override
    public void delete(Long id) {
        posteoRepository.deleteById(id);
    }
}