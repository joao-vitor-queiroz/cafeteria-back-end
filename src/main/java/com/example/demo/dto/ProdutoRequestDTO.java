package com.example.demo.dto;

import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

@Schema(description = "Dados de entrada para criar ou atualizar um produto do cardápio")
public record ProdutoRequestDTO(

        @Schema(example = "Cappuccino")
        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 120, message = "O nome deve ter no máximo 120 caracteres")
        String nome,

        @Schema(example = "Espresso com leite vaporizado e espuma")
        @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres")
        String descricao,

        @Schema(example = "12.50")
        @NotNull(message = "O preço é obrigatório")
        @Positive(message = "O preço deve ser maior que zero")
        Double preco,

        @Schema(example = "Bebidas quentes")
        @NotBlank(message = "A categoria é obrigatória")
        @Size(max = 60, message = "A categoria deve ter no máximo 60 caracteres")
        String categoria,

        @Schema(description = "Se não informado, o produto é criado como disponível", example = "true")
        Boolean disponivel,

        @Schema(example = "5")
        @Min(value = 0, message = "O tempo de preparo não pode ser negativo")
        Integer tempoPreparoMinutos,

        @Schema(description = "Ids dos ingredientes usados no preparo (opcional)", example = "[1, 2]")
        Set<Long> ingredientesIds) {
}
