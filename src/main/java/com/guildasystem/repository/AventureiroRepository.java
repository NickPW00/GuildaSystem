package com.guildasystem.repository;

import com.guildasystem.model.Aventureiro;
import com.guildasystem.enums.ClasseEnum;
import java.util.List;
import java.util.Optional;

public interface AventureiroRepository {
    Aventureiro salvar(Aventureiro aventureiro);
    Optional<Aventureiro> buscarPorId(Long id);
    List<Aventureiro> listarTodos();
    void deletarCompanheiro(Long id);
}