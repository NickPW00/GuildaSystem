package com.guildasystem.service;

import com.guildasystem.dto.AventureiroDTO;
import com.guildasystem.dto.CompanheiroDTO;
import com.guildasystem.model.Aventureiro;
import com.guildasystem.enums.ClasseEnum;
import java.util.List;

public interface AventureiroService {
    Aventureiro registrar(AventureiroDTO dto);
    List<Aventureiro> listar(ClasseEnum classe, Boolean ativo, Integer nivelMinimo, int page, int size);
    long contarComFiltros(ClasseEnum classe, Boolean ativo, Integer nivelMinimo);
    Aventureiro buscarPorId(Long id);
    Aventureiro atualizar(Long id, AventureiroDTO dto);
    void encerrarVinculo(Long id);
    void recrutarNovamente(Long id);
    Aventureiro definirCompanheiro(Long id, CompanheiroDTO dto);
    void removerCompanheiro(Long id);
}