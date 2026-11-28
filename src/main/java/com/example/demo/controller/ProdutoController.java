package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProdutoRequestDTO;
import com.example.demo.dto.ProdutoResponseDTO;
import com.example.demo.service.ProdutoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
@Tag(name = "Produtos", description = "Cardápio da cafeteria")
public class ProdutoController {

    private final ProdutoService produtoService;

    @GetMapping
    @Operation(summary = "Listar os produtos do cardápio (opcionalmente filtrando por categoria)")
    public List<ProdutoResponseDTO> listarProdutos(@RequestParam(required = false) String categoria) {
        return produtoService.listarProdutos(categoria);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar produto pelo id")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado", content = @Content)
    public ProdutoResponseDTO buscarProdutoPeloId(@PathVariable Long id) {
        return produtoService.buscarProdutoPeloId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar um novo produto")
    @ApiResponse(responseCode = "404", description = "Algum ingrediente não foi encontrado", content = @Content)
    @ApiResponse(responseCode = "409", description = "Já existe produto com esse nome", content = @Content)
    public ProdutoResponseDTO criarProduto(@Valid @RequestBody ProdutoRequestDTO dto) {
        return produtoService.criarProduto(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar os dados de um produto")
    @ApiResponse(responseCode = "404", description = "Produto ou ingrediente não encontrado", content = @Content)
    @ApiResponse(responseCode = "409", description = "Já existe outro produto com esse nome", content = @Content)
    public ProdutoResponseDTO atualizarProduto(@PathVariable Long id, @Valid @RequestBody ProdutoRequestDTO dto) {
        return produtoService.atualizarProduto(id, dto);
    }

    @PatchMapping("/{id}/disponibilidade")
    @Operation(summary = "Marcar o produto como disponível ou indisponível")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado", content = @Content)
    public ProdutoResponseDTO alterarDisponibilidade(@PathVariable Long id, @RequestParam boolean disponivel) {
        return produtoService.alterarDisponibilidade(id, disponivel);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir um produto do cardápio")
    @ApiResponse(responseCode = "404", description = "Produto não encontrado", content = @Content)
    public void deletarProduto(@PathVariable Long id) {
        produtoService.deletarProduto(id);
    }
}
