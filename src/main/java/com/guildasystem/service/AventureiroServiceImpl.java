package com.guildasystem.service;

import com.guildasystem.dto.AventureiroDTO;
import com.guildasystem.dto.CompanheiroDTO;
import com.guildasystem.enums.ClasseEnum;
import com.guildasystem.exception.RecursoNaoEncontradoException;
import com.guildasystem.model.Aventureiro;
import com.guildasystem.model.Companheiro;
import com.guildasystem.repository.AventureiroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AventureiroServiceImpl implements AventureiroService {

    private final AventureiroRepository repository;

    public AventureiroServiceImpl(AventureiroRepository repository) {
        this.repository = repository;
    }

    @Override
    public Aventureiro registrar(AventureiroDTO dto) {
        Aventureiro aventureiro = new Aventureiro(dto.nome(), dto.classe(), dto.nivel());
        return repository.salvar(aventureiro);
    }

    @Override
    public List<Aventureiro> listar(ClasseEnum classe, Boolean ativo, Integer nivelMinimo, int page, int size) {
        return repository.listarTodos().stream()
                .filter(a -> classe == null || a.getClasse() == classe)
                .filter(a -> ativo == null || a.isAtivo() == ativo)
                .filter(a -> nivelMinimo == null || a.getNivel() >= nivelMinimo)
                .skip((long) page * size)
                .limit(size)
                .toList();
    }

    @Override
    public long contarComFiltros(ClasseEnum classe, Boolean ativo, Integer nivelMinimo) {
        return repository.listarTodos().stream()
                .filter(a -> classe == null || a.getClasse() == classe)
                .filter(a -> ativo == null || a.isAtivo() == ativo)
                .filter(a -> nivelMinimo == null || a.getNivel() >= nivelMinimo)
                .count();
    }

    @Override
    public Aventureiro buscarPorId(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aventureiro de id " + id + " não encontrado"));
    }

    @Override
    public Aventureiro atualizar(Long id, AventureiroDTO dto) {
        Aventureiro aventureiro = buscarPorId(id);
        aventureiro.setNome(dto.nome());
        aventureiro.setClasse(dto.classe());
        aventureiro.setNivel(dto.nivel());
        return repository.salvar(aventureiro);
    }

    @Override
    public void encerrarVinculo(Long id) {
        Aventureiro aventureiro = buscarPorId(id);
        aventureiro.setAtivo(false);
        repository.salvar(aventureiro);
    }

    @Override
    public void recrutarNovamente(Long id) {
        Aventureiro aventureiro = buscarPorId(id);
        aventureiro.setAtivo(true);
        repository.salvar(aventureiro);
    }

    @Override
    public Aventureiro definirCompanheiro(Long id, CompanheiroDTO dto) {
        Aventureiro aventureiro = buscarPorId(id);
        aventureiro.setCompanheiro(new Companheiro(dto.nome(), dto.especie(), dto.lealdade()));
        return repository.salvar(aventureiro);
    }

    @Override
    public void removerCompanheiro(Long id) {
        buscarPorId(id);
        repository.deletarCompanheiro(id);
    }
}