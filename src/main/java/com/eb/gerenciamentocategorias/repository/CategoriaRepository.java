package com.eb.gerenciamentocategorias.repository;

import com.eb.gerenciamentocategorias.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
