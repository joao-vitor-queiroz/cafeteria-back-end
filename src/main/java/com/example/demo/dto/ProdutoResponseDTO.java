package com.example.demo.dto;

import java.util.Comparator;
import java.util.List;

import com.example.demo.model.Ingredientes;
import com.example.demo.model.Produto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados de saída de um produto do cardápio")
public record ProdutoResponseDTO(
        Long id,
        String nome,
        String descricao,
        Double preco,
        String categoria,
        Boolean disponivel,
        Integer tempoPreparoMinutos,
        List<IngredienteResumo> ingredientes) {

    @Schema(description = "Resumo de um ingrediente usado no produto")
    public record IngredienteResumo(Long id, String nome) {

        static IngredienteResumo fromEntity(Ingredientes i) {
            return new IngredienteResumo(i.getIdIngrediente(), i.getNome());
        }
    }

    public static ProdutoResponseDTO fromEntity(Produto p) {
        return new ProdutoResponseDTO(
                p.getId(),
                p.getNome(),
                p.getDescricao(),
                p.getPreco(),
                p.getCategoria(),
                p.getDisponivel(),
                p.getTempoPreparoMinutos(),
                p.getIngredientes().stream()
                        .map(IngredienteResumo::fromEntity)
                        .sorted(Comparator.comparing(IngredienteResumo::id))
                        .toList());
    }
}
