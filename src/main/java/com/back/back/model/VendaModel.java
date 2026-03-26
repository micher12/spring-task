package com.back.back.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "TB_VENDA")
public class VendaModel {

    @Id
    private String id;

    @ManyToOne
    @JoinColumn(name = "fk_id_produto", referencedColumnName = "id_produto")
    @NotNull(message = "Campo produto é obrigatório")
    private ProdutoModel produto;

    @NotNull(message = "Campo unidades é obrigatório!")
    @Column(nullable = false)
    @Min(value = 1, message = "Campo unidades precisa ser maior ou igual a 1")
    private Integer unidades;

    @ManyToOne
    @JoinColumn(name = "fk_id_cliente", referencedColumnName = "id_cliente")
    @NotNull(message = "Campo cliente é obrigatório")
    private ClienteModel cliente;

    @CreationTimestamp
    private LocalDateTime data;

}
