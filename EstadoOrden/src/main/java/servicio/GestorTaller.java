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
import modelo.EquipoReparacion;
import modelo.EstadoOrden;

public class GestorTaller {

    private final ArrayList<EquipoReparacion> ordenes = new ArrayList<>();

    public void agregar(EquipoReparacion equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo.");
        }
        ordenes.add(equipo);
    }

    public ArrayList<EquipoReparacion> getOrdenes() {
        return ordenes;
    }

    public ArrayList<EquipoReparacion> filtrar(EstadoOrden estado) {
        ArrayList<EquipoReparacion> lista = new ArrayList<>();
        for (EquipoReparacion e : ordenes) {
            if (e.getEstado() == estado) {
                lista.add(e);
            }
        }
        return lista;
    }

    public EquipoReparacion buscar(String codigo) {
        for (EquipoReparacion e : ordenes) {
            if (e.getCodigoOrden().equalsIgnoreCase(codigo)) {
                return e;
            }
        }
        return null;
    }

    public EstadoOrden avanzarEstado(String codigo) {
        EquipoReparacion equipo = buscar(codigo);
        if (equipo == null) {
            throw new IllegalArgumentException("No existe la orden: " + codigo);
        }
        equipo.avanzarEstado();
        return equipo.getEstado();
    }

    public double getTotalRecaudado() {
        double total = 0;
        for (EquipoReparacion e : ordenes) {
            if (e.getEstado() == EstadoOrden.ENTREGADO) {
                total += e.calcularPresupuesto();
            }
        }
        return total;
    }
}