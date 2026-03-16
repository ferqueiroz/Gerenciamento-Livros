package com.queiroz.Gerenciamento_Livros.controllers;

import com.queiroz.Gerenciamento_Livros.repositorys.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/livros")
public class LivroController {
    @Autowired
    LivroRepository livroRepository;
}
