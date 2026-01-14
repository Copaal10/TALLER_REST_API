package com.alberto.dev.blog_api.repository;

import com.alberto.dev.blog_api.model.Posteo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository ya trae findAll, findById, save, delete... todo incluido!
@Repository
public interface IposteoRepository extends JpaRepository<Posteo, Long> {
}