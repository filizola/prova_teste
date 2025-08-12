package com.filizola;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "planta", uniqueConstraints = {@UniqueConstraint(columnNames = "codigo")})
public class Planta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Código é obrigatório")
    @Pattern(regexp = "\\d+", message = "O código deve conter apenas números")
    @Column(nullable = false, unique = true)
    private String codigo;

    @Size(max = 10, message = "A descrição pode ter no máximo 10 caracteres")
    @Pattern(regexp = "^[a-zA-Z0-9 ]*$", message = "A descrição deve conter apenas letras, números e espaço")
    private String descricao;

    // getters e setters
}
