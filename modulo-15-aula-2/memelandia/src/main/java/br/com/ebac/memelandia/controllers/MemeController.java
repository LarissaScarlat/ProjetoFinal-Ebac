package com.example.meme.controller;

import com.example.meme.model.Meme;
import com.example.meme.repository.MemeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Random;

@RestController
@RequestMapping("/memes")
public class MemeController {
    private final MemeRepository repo;

    public MemeController(MemeRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Meme create(@RequestBody Meme meme) {
        // Aqui você poderia validar chamando UserService e CategoryService
        return repo.save(meme);
    }

    @GetMapping
    public List<Meme> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Meme> get(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/random")
    public ResponseEntity<Meme> random() {
        List<Meme> memes = repo.findAll();
        if (memes.isEmpty()) return ResponseEntity.noContent().build();
        int index = new Random().nextInt(memes.size());
        return ResponseEntity.ok(memes.get(index));
    }
}
