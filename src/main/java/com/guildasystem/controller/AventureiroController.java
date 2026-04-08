package com.guildasystem.controller;

import com.guildasystem.dto.AventureiroDTO;
import com.guildasystem.dto.CompanheiroDTO;
import com.guildasystem.enums.ClasseEnum;
import com.guildasystem.model.Aventureiro;
import com.guildasystem.service.AventureiroService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/aventureiros")
@RequiredArgsConstructor
@Validated
public class AventureiroController {

    private final AventureiroService service;

    // 1) Registrar
    @PostMapping
    public ResponseEntity<Aventureiro> registrar(@RequestBody @Valid AventureiroDTO dto) {
        Aventureiro criado = service.registrar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // 2) Listar com filtros e paginação
    @GetMapping
    public ResponseEntity<List<Aventureiro>> listar(
            @RequestParam(required = false) ClasseEnum classe,
            @RequestParam(required = false) Boolean ativo,
            @RequestParam(required = false) Integer nivelMinimo,
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "10") @Min(1) @Max(50) int size) {

        List<Aventureiro> resultado = service.listar(classe, ativo, nivelMinimo, page, size);
        long total = service.contarComFiltros(classe, ativo, nivelMinimo);
        long totalPages = (long) Math.ceil((double) total / size);

        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Total-Count", String.valueOf(total));
        headers.add("X-Page", String.valueOf(page));
        headers.add("X-Size", String.valueOf(size));
        headers.add("X-Total-Pages", String.valueOf(totalPages));

        return ResponseEntity.ok().headers(headers).body(resultado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aventureiro> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Aventureiro> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AventureiroDTO dto) {
        return ResponseEntity.ok(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}/vinculo")
    public ResponseEntity<Void> encerrarVinculo(@PathVariable Long id) {
        service.encerrarVinculo(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/recrutar")
    public ResponseEntity<Void> recrutarNovamente(@PathVariable Long id) {
        service.recrutarNovamente(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/companheiro")
    public ResponseEntity<Aventureiro> definirCompanheiro(
            @PathVariable Long id,
            @RequestBody @Valid CompanheiroDTO dto) {
        return ResponseEntity.ok(service.definirCompanheiro(id, dto));
    }

    @DeleteMapping("/{id}/companheiro")
    public ResponseEntity<Void> removerCompanheiro(@PathVariable Long id) {
        service.removerCompanheiro(id);
        return ResponseEntity.noContent().build();
    }
}