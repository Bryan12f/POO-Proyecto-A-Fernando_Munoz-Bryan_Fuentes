/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Bryan Fuentes
 */
public enum Urgencia {

    BAJA("Baja", 0.00),
    MEDIA("Media", 0.10),
    ALTA("Alta", 0.25);

    private final String descripcion;
    private final double recargo;

    Urgencia(String descripcion, double recargo) {
        this.descripcion = descripcion;
        this.recargo = recargo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getRecargo() {
        return recargo;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}