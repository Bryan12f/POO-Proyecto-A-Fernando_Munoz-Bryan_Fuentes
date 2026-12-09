/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
/**
 *
 * @author Bryan Fuentes
 */
public abstract class EquipoReparacion {

    private static int contador = 0;

    private final String codigoOrden;
    private String nombreCliente;
    private String marca;
    private String modelo;
    private EstadoOrden estado;
    private Urgencia urgencia;

    public EquipoReparacion(String nombreCliente, String marca, String modelo, Urgencia urgencia) {
        contador++;
        this.codigoOrden = "ORD-" + contador;
        setNombreCliente(nombreCliente);
        setMarca(marca);
        setModelo(modelo);
        setUrgencia(urgencia);
        this.estado = EstadoOrden.RECIBIDO;
    }

    public String getCodigoOrden() { return codigoOrden; }
    public String getNombreCliente() { return nombreCliente; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public EstadoOrden getEstado() { return estado; }
    public Urgencia getUrgencia() { return urgencia; }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca es obligatoria.");
        }
        this.marca = marca.trim();
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo es obligatorio.");
        }
        this.modelo = modelo.trim();
    }

    public void setUrgencia(Urgencia urgencia) {
        if (urgencia == null) {
            throw new IllegalArgumentException("Debe seleccionar una urgencia.");
        }
        this.urgencia = urgencia;
    }

    public void avanzarEstado() {
        if (estado.esFinal()) {
            throw new IllegalStateException("La orden ya fue entregada.");
        }
        estado = estado.siguiente();
    }

    public abstract double calcularPresupuesto();

    public abstract String getEspecificacionTecnica();
}