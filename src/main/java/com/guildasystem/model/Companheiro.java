package com.guildasystem.model;

import com.guildasystem.enums.EspecieEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Companheiro {
    private String nome;
    private EspecieEnum especie;
    private Integer lealdade;
}