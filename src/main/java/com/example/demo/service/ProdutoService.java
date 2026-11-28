package com.example.demo.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.ProdutoRequestDTO;
import com.example.demo.dto.ProdutoResponseDTO;
import com.example.demo.model.Ingredientes;
import com.example.demo.model.Produto;
import com.example.demo.repository.IngredientesRepository;
import com.example.demo.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final IngredientesRepository ingredientesRepository;

    @Transactional
    public ProdutoResponseDTO criarProduto(ProdutoRequestDTO dto) {
        String nome = dto.nome().trim();

        if (produtoRepository.existsByNomeIgnoreCase(nome)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um produto com este nome");
        }

        Produto produto = new Produto();
        preencher(produto, dto, nome);
        return ProdutoResponseDTO.fromEntity(produtoRepository.save(produto));
    }

    @Transactional(readOnly = true)
    public List<ProdutoResponseDTO> listarProdutos(String categoria) {
        List<Produto> produtos = (categoria == null || categoria.isBlank())
                ? produtoRepository.findAll()
                : produtoRepository.findByCategoriaIgnoreCase(categoria.trim());

        return produtos.stream()
                .map(ProdutoResponseDTO::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProdutoResponseDTO buscarProdutoPeloId(Long id) {
        return ProdutoResponseDTO.fromEntity(buscarEntidade(id));
    }

    @Transactional
    public ProdutoResponseDTO atualizarProduto(Long id, ProdutoRequestDTO dto) {
        Produto produto = buscarEntidade(id);
        String nome = dto.nome().trim();

        if (produtoRepository.existsByNomeIgnoreCaseAndIdNot(nome, id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe outro produto com este nome");
        }

        preencher(produto, dto, nome);
        return ProdutoResponseDTO.fromEntity(produtoRepository.save(produto));
    }

    @Transactional
    public ProdutoResponseDTO alterarDisponibilidade(Long id, boolean disponivel) {
        Produto produto = buscarEntidade(id);
        produto.setDisponivel(disponivel);
        return ProdutoResponseDTO.fromEntity(produtoRepository.save(produto));
    }

    @Transactional
    public void deletarProduto(Long id) {
        // Remove também as linhas da tabela de ligação com os ingredientes.
        // Quando a Pedido existir, vale bloquear a exclusão de produtos que já foram pedidos.
        produtoRepository.delete(buscarEntidade(id));
    }

    private Produto buscarEntidade(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não encontrado"));
    }

    private void preencher(Produto produto, ProdutoRequestDTO dto, String nome) {
        produto.setNome(nome);
        produto.setDescricao(dto.descricao());
        produto.setPreco(dto.preco());
        produto.setCategoria(dto.categoria().trim());
        produto.setDisponivel(dto.disponivel() != null ? dto.disponivel() : Boolean.TRUE);
        produto.setTempoPreparoMinutos(dto.tempoPreparoMinutos());
        produto.setIngredientes(buscarIngredientes(dto.ingredientesIds()));
    }

    private Set<Ingredientes> buscarIngredientes(Set<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return new HashSet<>();
        }

        List<Ingredientes> encontrados = ingredientesRepository.findAllById(ids);
        if (encontrados.size() != ids.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Um ou mais ingredientes informados não foram encontrados");
        }
        return new HashSet<>(encontrados);
    }
}
