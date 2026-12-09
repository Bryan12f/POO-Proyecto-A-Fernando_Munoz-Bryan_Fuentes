/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Bryan Fuentes
 */
public class Laptop extends EquipoReparacion {

    private double tamanoPantalla;
    private int memoriaRamGB;
    private boolean cambioTeclado;
    private boolean mantenimiento;

    public Laptop(String nombreCliente, String marca, String modelo, Urgencia urgencia,
                  double tamanoPantalla, int memoriaRamGB,
                  boolean cambioTeclado, boolean mantenimiento) {
        super(nombreCliente, marca, modelo, urgencia);
        setTamanoPantalla(tamanoPantalla);
        setMemoriaRamGB(memoriaRamGB);
        this.cambioTeclado = cambioTeclado;
        this.mantenimiento = mantenimiento;
    }

    public double getTamanoPantalla() { return tamanoPantalla; }

    public void setTamanoPantalla(double tamanoPantalla) {
        if (tamanoPantalla < 11.0 || tamanoPantalla > 18.0) {
            throw new IllegalArgumentException("La pantalla debe medir entre 11 y 18 pulgadas.");
        }
        this.tamanoPantalla = tamanoPantalla;
    }

    public int getMemoriaRamGB() { return memoriaRamGB; }

    public void setMemoriaRamGB(int memoriaRamGB) {
        if (memoriaRamGB < 2 || memoriaRamGB > 128) {
            throw new IllegalArgumentException("La RAM debe estar entre 2 y 128 GB.");
        }
        this.memoriaRamGB = memoriaRamGB;
    }

    public boolean isCambioTeclado() { return cambioTeclado; }
    public void setCambioTeclado(boolean cambioTeclado) { this.cambioTeclado = cambioTeclado; }

    public boolean isMantenimiento() { return mantenimiento; }
    public void setMantenimiento(boolean mantenimiento) { this.mantenimiento = mantenimiento; }

    @Override
    public double calcularPresupuesto() {
        double total = 400;
        if (cambioTeclado) total += 950;
        if (mantenimiento) total += 750;
        return total * (1 + getUrgencia().getRecargo());
    }

    @Override
    public String getEspecificacionTecnica() {
        return "Laptop " + getMarca() + " " + getModelo()
                + " | " + tamanoPantalla + " pulgadas"
                + " | " + memoriaRamGB + " GB RAM"
                + " | Teclado: " + (cambioTeclado ? "Sí" : "No")
                + " | Mantenimiento: " + (mantenimiento ? "Sí" : "No");
    }
}