package com.guildasystem.repository;

import com.guildasystem.enums.ClasseEnum;
import com.guildasystem.enums.EspecieEnum;
import com.guildasystem.model.Aventureiro;
import com.guildasystem.model.Companheiro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class AventureiroRepositoryImpl implements AventureiroRepository {

    private final List<Aventureiro> banco = new ArrayList<>();

    public AventureiroRepositoryImpl() {
        popular();
    }

    @Override
    public Aventureiro salvar(Aventureiro aventureiro) {
        banco.removeIf(a -> a.getId().equals(aventureiro.getId()));
        banco.add(aventureiro);
        return aventureiro;
    }

    @Override
    public Optional<Aventureiro> buscarPorId(Long id) {
        return banco.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Aventureiro> listarTodos() {
        return banco.stream()
                .sorted((a, b) -> Long.compare(a.getId(), b.getId()))
                .toList();
    }

    @Override
    public void deletarCompanheiro(Long id) {
        buscarPorId(id).ifPresent(a -> a.setCompanheiro(null));
    }

    private void popular() {
        ClasseEnum[] classes = ClasseEnum.values();
        EspecieEnum[] especies = EspecieEnum.values();
        String[] nomes = {
                "Aldric", "Brynn", "Cedric", "Dara", "Elan",
                "Fiona", "Gareth", "Hana", "Ivan", "Jora",
                "Kael", "Lira", "Maren", "Nolan", "Orin",
                "Pira", "Quinn", "Rael", "Sora", "Tarn"
        };

        for (int i = 0; i < 100; i++) {
            ClasseEnum classe = classes[i % classes.length];
            String nome = nomes[i % nomes.length] + " " + (i + 1);
            int nivel = (i % 20) + 1;
            boolean ativo = i % 5 != 0;

            Aventureiro a = new Aventureiro(nome, classe, nivel);
            a.setAtivo(ativo);

            if (i % 3 == 0) {
                EspecieEnum especie = especies[i % especies.length];
                a.setCompanheiro(new Companheiro("Companheiro-" + (i + 1), especie, (i * 7) % 101));
            }

            banco.add(a);
        }
    }
}