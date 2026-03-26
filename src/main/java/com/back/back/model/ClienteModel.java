package com.back.back.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "TB_CLIENTE")
public class ClienteModel {

    @Id
    @Column(name = "id_cliente")
    private String id;

    @Column(length = 100, nullable = false, name = "nome_cliente")
    @NotBlank(message = "Campo nome é obrigatorio")
    private String nome;

    @Email(message = "E-mail inválido!")
    @NotBlank(message = "Campo e-mail é obrigatorio")
    @Column(nullable = false, name = "email_cliente", unique = true)
    private String email;

    @Column(nullable = false, length = 500, name = "endereco_cliente")
    @NotBlank(message = "Campo endereço é obrigatorio")
    @Length(min = 20, message = "Endereço é muito pequeno!")
    private String endereco;

}
