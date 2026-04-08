package com.guildasystem.dto;

import jakarta.validation.constraints.*;
import com.guildasystem.enums.ClasseEnum;

public record AventureiroDTO (
        @NotBlank(message = "Nome deve ser informado")
        String nome,
        @NotNull(message = "Classe deve ser informada corretamente.")
        ClasseEnum classe,
        @NotNull(message = "Nível deve ser informado.")
        @Min(message = "Nível informado deve ser no mínimo 1", value = 1)
        Integer nivel
){}
