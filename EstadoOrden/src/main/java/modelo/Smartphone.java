/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Bryan Fuentes
 */
public class Smartphone extends EquipoReparacion {

    private double tamanoPantalla;
    private boolean cambioPantalla;
    private boolean cambioBateria;

    public Smartphone(String nombreCliente, String marca, String modelo, Urgencia urgencia,
                      double tamanoPantalla, boolean cambioPantalla, boolean cambioBateria) {
        super(nombreCliente, marca, modelo, urgencia);
        setTamanoPantalla(tamanoPantalla);
        this.cambioPantalla = cambioPantalla;
        this.cambioBateria = cambioBateria;
    }

    public double getTamanoPantalla() { return tamanoPantalla; }

    public void setTamanoPantalla(double tamanoPantalla) {
        if (tamanoPantalla < 4.0 || tamanoPantalla > 8.0) {
            throw new IllegalArgumentException("La pantalla debe medir entre 4 y 8 pulgadas.");
        }
        this.tamanoPantalla = tamanoPantalla;
    }

    public boolean isCambioPantalla() { return cambioPantalla; }
    public void setCambioPantalla(boolean cambioPantalla) { this.cambioPantalla = cambioPantalla; }

    public boolean isCambioBateria() { return cambioBateria; }
    public void setCambioBateria(boolean cambioBateria) { this.cambioBateria = cambioBateria; }

    @Override
    public double calcularPresupuesto() {
        double total = 300;
        if (cambioPantalla) total += 1400;
        if (cambioBateria) total += 650;
        return total * (1 + getUrgencia().getRecargo());
    }

    @Override
    public String getEspecificacionTecnica() {
        return "Smartphone " + getMarca() + " " + getModelo()
                + " | " + tamanoPantalla + " pulgadas"
                + " | Pantalla: " + (cambioPantalla ? "Sí" : "No")
                + " | Batería: " + (cambioBateria ? "Sí" : "No");
    }
}