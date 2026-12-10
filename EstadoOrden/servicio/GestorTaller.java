/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;
/**
 *
 * @author Bryan Fuentes
 */
import java.util.ArrayList;
import java.util.List;
import modelo.EquipoReparacion;


public class GestorTaller {

    private final ArrayList<EquipoReparacion> ordenes = new ArrayList<>();

    public void registrarOrden(EquipoReparacion equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        ordenes.add(equipo);
    }

    public EquipoReparacion buscar(String codigo) {
        for (EquipoReparacion e : ordenes) {
            if (e.getCodigoOrden().equalsIgnoreCase(codigo)) {
                return e;
            }
        }
        return null;
    }

    public boolean avanzarEstado(String codigo) {
        EquipoReparacion equipo = buscar(codigo);
        return equipo != null && equipo.avanzarEstado();
    }

    public List<EquipoReparacion> filtrarPorEstado(String estado) {
        if (estado == null || "TODOS".equals(estado)) {
            return new ArrayList<>(ordenes);
        }
        List<EquipoReparacion> resultado = new ArrayList<>();
        for (EquipoReparacion e : ordenes) {
            if (e.getEstado().equals(estado)) {
                resultado.add(e);
            }
        }
        return resultado;
    }

    public List<EquipoReparacion> getOrdenes() {
        return new ArrayList<>(ordenes);
    }

    public double getRecaudacionTotal() {
        double total = 0;
        for (EquipoReparacion e : ordenes) {
            total += e.calcularPresupuesto();
        }
        return total;
    }
}
