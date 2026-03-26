package com.back.back.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "TB_PRODUTO")
public class ProdutoModel {

    @Id
    @Column(name = "id_produto")
    private String id;

    @Column(nullable = false, name = "nome_produto")
    @NotBlank(message = "O campo nome é obrigatorio!")
    private String nome;

    @Column(nullable = false, name = "valor_produto")
    @NotNull(message = "O campo valor é obrigatorio!")
    private BigDecimal valor;

    @Column(nullable = false, name = "quantidade_produto")
    @NotNull(message = "O campo quantidade é obrigatorio!")
    private Integer quantidade;

}
