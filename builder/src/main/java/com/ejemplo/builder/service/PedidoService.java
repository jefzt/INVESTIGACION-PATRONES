package com.ejemplo.builder.service;

import org.springframework.stereotype.Service;

import com.ejemplo.builder.model.Pedido;
import com.ejemplo.builder.model.Pedido.PedidoBuilder;

@Service
public class PedidoService {

    /**
     * Pedido completo con todos los atributos
     */
    public Pedido crearPedidoCompleto() {
        return new PedidoBuilder("Carlos Ramirez", "Smartphone Galaxy A55", 1299000.0)
                .direccionEnvio("Calle 45 # 23-10, Bogota")
                .metodoPago("Tarjeta de credito")
                .cuponDescuento("DESCUENTO10")
                .notasAdicionales("Entregar en la tarde")
                .envioExpress(true)
                .build();
    }

    /**
     * Pedido minimo solo con atributos obligatorios
     */
    public Pedido crearPedidoMinimo() {
        return new PedidoBuilder("Laura Gomez", "Audifonos Bluetooth", 350000.0)
                .build();
    }

    /**
     * Pedido con algunos atributos opcionales
     */
    public Pedido crearPedidoParcial() {
        return new PedidoBuilder("Juan Perez", "Teclado Mecanico", 280000.0)
                .metodoPago("PSE")
                .envioExpress(false)
                .build();
    }
}