package com.queiroz.Gerenciamento_Livros.services;

import com.queiroz.Gerenciamento_Livros.models.LivroModel;
import com.queiroz.Gerenciamento_Livros.repositorys.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
    @Autowired
    LivroRepository livroRepository;

    public LivroModel criarLivro(LivroModel livroModel) {
        return livroRepository.save(livroModel);
    }

    public List<LivroModel> listarLivros() {
        return livroRepository.findAll();
    }

    public Optional<LivroModel> buscarLivro(Long id) {
        return livroRepository.findById(id);
    }

    public void excluirLivro(Long id) {
        livroRepository.deleteById(id);
    }
}
