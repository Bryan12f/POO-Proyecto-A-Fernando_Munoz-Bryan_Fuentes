/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Bryan Fuentes
 */
public class ConsolaVideojuegos extends EquipoReparacion {

    private int almacenamientoGB;
    private boolean reparacionHdmi;
    private boolean limpieza;

    public ConsolaVideojuegos(String nombreCliente, String marca, String modelo, Urgencia urgencia,
                              int almacenamientoGB, boolean reparacionHdmi, boolean limpieza) {
        super(nombreCliente, marca, modelo, urgencia);
        setAlmacenamientoGB(almacenamientoGB);
        this.reparacionHdmi = reparacionHdmi;
        this.limpieza = limpieza;
    }

    public int getAlmacenamientoGB() { return almacenamientoGB; }

    public void setAlmacenamientoGB(int almacenamientoGB) {
        if (almacenamientoGB < 32 || almacenamientoGB > 4096) {
            throw new IllegalArgumentException("El almacenamiento debe estar entre 32 y 4096 GB.");
        }
        this.almacenamientoGB = almacenamientoGB;
    }

    public boolean isReparacionHdmi() { return reparacionHdmi; }
    public void setReparacionHdmi(boolean reparacionHdmi) { this.reparacionHdmi = reparacionHdmi; }

    public boolean isLimpieza() { return limpieza; }
    public void setLimpieza(boolean limpieza) { this.limpieza = limpieza; }

    @Override
    public double calcularPresupuesto() {
        double total = 350;
        if (reparacionHdmi) total += 850;
        if (limpieza) total += 450;
        return total * (1 + getUrgencia().getRecargo());
    }

    @Override
    public String getEspecificacionTecnica() {
        return "Consola " + getMarca() + " " + getModelo()
                + " | " + almacenamientoGB + " GB"
                + " | HDMI: " + (reparacionHdmi ? "Sí" : "No")
                + " | Limpieza: " + (limpieza ? "Sí" : "No");
    }
}