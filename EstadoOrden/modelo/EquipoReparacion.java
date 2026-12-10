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

    public static final String URGENCIA_NORMAL = "NORMAL";
    public static final String URGENCIA_PRIORITARIO = "PRIORITARIO";
    public static final String URGENCIA_GARANTIA = "GARANTIA";

    public static final String ESTADO_RECIBIDO = "RECIBIDO";
    public static final String ESTADO_EN_DIAGNOSTICO = "EN_DIAGNOSTICO";
    public static final String ESTADO_LISTO_ENTREGA = "LISTO_ENTREGA";

    private static int contador = 100;

    private final String codigoOrden;
    private String nombreCliente;
    private String fallaReportada;
    private String estado;
    private String urgencia;
    private int horasManoObra;
    private boolean respaldoDatos;
    private boolean limpiezaInterna;

    public EquipoReparacion(String nombreCliente, String fallaReportada, String urgencia,
            int horasManoObra, boolean respaldoDatos, boolean limpiezaInterna) {
        setNombreCliente(nombreCliente);
        setFallaReportada(fallaReportada);
        setUrgencia(urgencia);
        setHorasManoObra(horasManoObra);
        this.respaldoDatos = respaldoDatos;
        this.limpiezaInterna = limpiezaInterna;
        this.estado = ESTADO_RECIBIDO;
        // El codigo se genera al final: si los datos base son invalidos no se gasta un numero
        contador++;
        this.codigoOrden = "ORD-" + contador;
    }

    public String getCodigoOrden() { return codigoOrden; }
    public String getNombreCliente() { return nombreCliente; }
    public String getFallaReportada() { return fallaReportada; }
    public String getEstado() { return estado; }
    public String getUrgencia() { return urgencia; }
    public int getHorasManoObra() { return horasManoObra; }
    public boolean isRespaldoDatos() { return respaldoDatos; }
    public boolean isLimpiezaInterna() { return limpiezaInterna; }

    public final void setNombreCliente(String nombreCliente) {
        if (nombreCliente == null || nombreCliente.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }
        this.nombreCliente = nombreCliente.trim();
    }

    public final void setFallaReportada(String fallaReportada) {
        if (fallaReportada == null || fallaReportada.trim().length() < 5) {
            throw new IllegalArgumentException("La falla debe tener al menos 5 caracteres.");
        }
        this.fallaReportada = fallaReportada.trim();
    }

    public final void setUrgencia(String urgencia) {
        String valor = (urgencia == null) ? "" : urgencia.trim().toUpperCase();
        if (!valor.equals(URGENCIA_NORMAL)
                && !valor.equals(URGENCIA_PRIORITARIO)
                && !valor.equals(URGENCIA_GARANTIA)) {
            throw new IllegalArgumentException(
                    "La urgencia debe ser NORMAL, PRIORITARIO o GARANTIA.");
        }
        this.urgencia = valor;
    }

    public final void setHorasManoObra(int horasManoObra) {
        if (horasManoObra < 1 || horasManoObra > 40) {
            throw new IllegalArgumentException("Las horas de mano de obra deben estar entre 1 y 40.");
        }
        this.horasManoObra = horasManoObra;
    }

    public void setRespaldoDatos(boolean respaldoDatos) { this.respaldoDatos = respaldoDatos; }
    public void setLimpiezaInterna(boolean limpiezaInterna) { this.limpiezaInterna = limpiezaInterna; }


    public boolean avanzarEstado() {
        if (ESTADO_RECIBIDO.equals(estado)) {
            estado = ESTADO_EN_DIAGNOSTICO;
            return true;
        }
        if (ESTADO_EN_DIAGNOSTICO.equals(estado)) {
            estado = ESTADO_LISTO_ENTREGA;
            return true;
        }
        return false;
    }

    protected double aplicarServiciosYUrgencia(double subtotal) {
        if (respaldoDatos) subtotal += 200.00;
        if (limpiezaInterna) subtotal += 150.00;
        if (URGENCIA_GARANTIA.equals(urgencia)) return 0.00;
        if (URGENCIA_PRIORITARIO.equals(urgencia)) subtotal *= 1.25;
        return subtotal;
    }

    public abstract double calcularPresupuesto();

    public abstract String getEspecificacionTecnica();
}
