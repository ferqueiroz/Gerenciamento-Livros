package com.queiroz.Gerenciamento_Livros.repositorys;

import com.queiroz.Gerenciamento_Livros.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
}
