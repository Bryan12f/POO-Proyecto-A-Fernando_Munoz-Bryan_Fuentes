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

    private String sistemaOperativo;
    private boolean cambioPantalla;

    public Smartphone(String nombreCliente, String fallaReportada, String urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna,
            String sistemaOperativo, boolean cambioPantalla) {
        super(nombreCliente, fallaReportada, urgencia, horasManoObra,
                respaldoDatos, limpiezaInterna);
        setSistemaOperativo(sistemaOperativo);
        this.cambioPantalla = cambioPantalla;
    }

    public String getSistemaOperativo() { return sistemaOperativo; }

    public final void setSistemaOperativo(String sistemaOperativo) {
        if (sistemaOperativo == null) {
            throw new IllegalArgumentException("El sistema operativo debe ser Android o iOS.");
        }
        String valor = sistemaOperativo.trim();
        if (valor.equalsIgnoreCase("Android")) {
            this.sistemaOperativo = "Android";
        } else if (valor.equalsIgnoreCase("iOS")) {
            this.sistemaOperativo = "iOS";
        } else {
            throw new IllegalArgumentException("El sistema operativo debe ser Android o iOS.");
        }
    }

    public boolean isCambioPantalla() { return cambioPantalla; }
    public void setCambioPantalla(boolean cambioPantalla) { this.cambioPantalla = cambioPantalla; }

    @Override
    public double calcularPresupuesto() {
        double subtotal = getHorasManoObra() * 250.00;
        if (cambioPantalla) subtotal += 1800.00;
        return aplicarServiciosYUrgencia(subtotal);
    }

    @Override
    public String getEspecificacionTecnica() {
        return sistemaOperativo + (cambioPantalla ? " - Cambio de pantalla" : "");
    }
}
