package com.ejemplo.builder.model;

import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class Pedido {

    // Atributos obligatorios
    private final String nombreCliente;
    private final String producto;
    private final Double precio;

    // Atributos opcionales
    private final String direccionEnvio;
    private final String metodoPago;
    private final String cuponDescuento;
    private final String notasAdicionales;
    private final Boolean envioExpress;

    // Constructor privado: solo PedidoBuilder puede crear Pedido
    private Pedido(PedidoBuilder builder) {
        this.nombreCliente = builder.nombreCliente;
        this.producto = builder.producto;
        this.precio = builder.precio;
        this.direccionEnvio = builder.direccionEnvio;
        this.metodoPago = builder.metodoPago;
        this.cuponDescuento = builder.cuponDescuento;
        this.notasAdicionales = builder.notasAdicionales;
        this.envioExpress = builder.envioExpress;
    }

    // Clase Builder interna
    public static class PedidoBuilder {

        // Obligatorios
        private final String nombreCliente;
        private final String producto;
        private final Double precio;

        // Opcionales con valores por defecto
        private String direccionEnvio = "Sin dirección";
        private String metodoPago = "Efectivo";
        private String cuponDescuento = "Sin cupón";
        private String notasAdicionales = "Sin notas";
        private Boolean envioExpress = false;

        // Constructor con atributos obligatorios
        public PedidoBuilder(String nombreCliente, String producto, Double precio) {
            this.nombreCliente = nombreCliente;
            this.producto = producto;
            this.precio = precio;
        }

        public PedidoBuilder direccionEnvio(String direccionEnvio) {
            this.direccionEnvio = direccionEnvio;
            return this;
        }

        public PedidoBuilder metodoPago(String metodoPago) {
            this.metodoPago = metodoPago;
            return this;
        }

        public PedidoBuilder cuponDescuento(String cuponDescuento) {
            this.cuponDescuento = cuponDescuento;
            return this;
        }

        public PedidoBuilder notasAdicionales(String notasAdicionales) {
            this.notasAdicionales = notasAdicionales;
            return this;
        }

        public PedidoBuilder envioExpress(Boolean envioExpress) {
            this.envioExpress = envioExpress;
            return this;
        }

        // Método final que construye el objeto
        public Pedido build() {
            return new Pedido(this);
        }
    }
}