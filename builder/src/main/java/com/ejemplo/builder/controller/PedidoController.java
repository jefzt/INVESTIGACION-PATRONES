package com.ejemplo.builder.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ejemplo.builder.model.Pedido;
import com.ejemplo.builder.service.PedidoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    /**
     * Pedido completo con todos los atributos opcionales
     */
    @GetMapping("/completo")
    public Pedido pedidoCompleto() {
        return pedidoService.crearPedidoCompleto();
    }

    /**
     * Pedido minimo solo con obligatorios
     */
    @GetMapping("/minimo")
    public Pedido pedidoMinimo() {
        return pedidoService.crearPedidoMinimo();
    }

    /**
     * Pedido con algunos opcionales
     */
    @GetMapping("/parcial")
    public Pedido pedidoParcial() {
        return pedidoService.crearPedidoParcial();
    }
}