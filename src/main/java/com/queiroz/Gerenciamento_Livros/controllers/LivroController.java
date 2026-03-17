package com.queiroz.Gerenciamento_Livros.controllers;

import com.queiroz.Gerenciamento_Livros.models.LivroModel;
import com.queiroz.Gerenciamento_Livros.repositorys.LivroRepository;
import com.queiroz.Gerenciamento_Livros.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/livros")
public class LivroController {
    @Autowired
    LivroService livroService;

    @PostMapping
    public ResponseEntity<LivroModel> criarLivro(LivroModel livroModel) {
        return ResponseEntity.status(201).body(livroService.criarLivro(livroModel));
    }

    @GetMapping
    public ResponseEntity<List<LivroModel>> listarLivros() {
        return ResponseEntity.ok().body(livroService.listarLivros());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroModel> buscarLivro(@PathVariable Long id) {
        Optional<LivroModel> livro = livroService.buscarLivro(id);

        if (livro.isPresent())
            return ResponseEntity.ok().body(livro.get());
        else
            return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<LivroModel> deletarLivro(@PathVariable Long id) {
        livroService.excluirLivro(id);

        return ResponseEntity.noContent().build();
    }
}
