package com.example.meme.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.meme.model.Meme;

public interface MemeRepository extends JpaRepository<Meme, Long> {}
