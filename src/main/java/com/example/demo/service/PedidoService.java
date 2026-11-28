package com.example.demo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.model.Pedido;
import com.example.demo.repository.PedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;

    
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }
    
    public Pedido buscarPedidoPeloId(Long id) {
        return pedidoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND, "Pedido não encontrado"));
    }
        
    public Pedido criarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    public Pedido atualizarPedido(Long id, Pedido pedido) {
        Pedido novoPedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Pedido não encontrado"));

        novoPedido.setIdPedido(pedido.getIdPedido());
        novoPedido.setDataHora(pedido.getDataHora());
        novoPedido.setEstado(pedido.getEstado());
        novoPedido.setTotal(pedido.getTotal());

        return pedidoRepository.save(novoPedido);
    }

    public void deletarPedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Pedido não encontrado");
        }
        pedidoRepository.deleteById(id);
    }
}
