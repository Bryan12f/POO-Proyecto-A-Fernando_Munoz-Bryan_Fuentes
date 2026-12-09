/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Bryan Fuentes
 */
public enum EstadoOrden {

    RECIBIDO("Recibido"),
    EN_DIAGNOSTICO("En diagnóstico"),
    EN_REPARACION("En reparación"),
    LISTO("Listo para entrega"),
    ENTREGADO("Entregado");

    private final String descripcion;

    EstadoOrden(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public EstadoOrden siguiente() {
        EstadoOrden[] estados = values();
        int indiceSiguiente = ordinal() + 1;
        return indiceSiguiente < estados.length ? estados[indiceSiguiente] : this;
    }

    public boolean esFinal() {
        return this == ENTREGADO;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}