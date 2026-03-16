package com.queiroz.Gerenciamento_Livros.services;

import com.queiroz.Gerenciamento_Livros.repositorys.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {
    @Autowired
    LivroRepository livroRepository;
}
