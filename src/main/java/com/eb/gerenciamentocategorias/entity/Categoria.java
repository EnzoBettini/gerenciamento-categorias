package com.eb.gerenciamentocategorias.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "Categoria")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_categoria")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nm_categoria", nullable = false)
    private String nome;

    @Column(name = "ds_categoria", nullable = false)
    private String descricao;

}
