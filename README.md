# Gestor de Órdenes de Servicio Técnico (TechRepair)

Proyecto A de Programación Orientada a Objetos, UNAH.
Aplicación de escritorio en Java (Swing) para registrar y dar seguimiento a las órdenes de reparación de un taller de electrónica.

**Integrantes**
- Fernando Muñoz (`Fernando-munoz-boop`): interfaz gráfica (`vista`)
- Bryan Fuentes (`Bryan12f`): lógica del negocio (`modelo` y `servicio`)

## Pilares de POO aplicados
- **Abstracción:** la clase abstracta `EquipoReparacion` define `calcularPresupuesto()` y `getEspecificacionTecnica()`.
- **Encapsulamiento:** atributos privados; los setters validan y lanzan `IllegalArgumentException`. El `codigoOrden` es inmutable.
- **Herencia:** `Smartphone`, `Laptop` y `ConsolaVideojuegos` extienden de `EquipoReparacion`.
- **Polimorfismo:** `GestorTaller` y la tabla trabajan con `EquipoReparacion`; cada subclase calcula su propio presupuesto.

## Estructura
```
EstadoOrden/src
├── modelo     EquipoReparacion, Smartphone, Laptop, ConsolaVideojuegos
├── servicio   GestorTaller
└── vista      FrmTechRepair (JFrame)
```

## Reglas de presupuesto
| Equipo | Cálculo |
|---|---|
| Smartphone | L 250.00 por hora + L 1,800.00 si lleva cambio de pantalla |
| Laptop | L 350.00 por hora (L 500.00 si es gamer) + L 1,200.00 si requiere repuesto importado |
| Consola | L 300.00 por hora + L 150.00 por cada control revisado |

- Servicios opcionales: respaldo de datos (+L 200.00) y limpieza interna (+L 150.00).
- Urgencia: `PRIORITARIO` suma 25% al subtotal; `GARANTIA` deja el presupuesto en L 0.00.

## Funciones de la interfaz
- Registrar órdenes, con validación de datos y mensajes de error.
- Los controles se habilitan según el tipo de equipo.
- Avanzar estado: `RECIBIDO` → `EN_DIAGNOSTICO` → `LISTO_ENTREGA`.
- Filtrar la tabla por estado.
- Recaudación proyectada total, actualizada en cada cambio.

## Cómo ejecutarlo
1. Abrir Apache NetBeans (con JDK 17 o superior).
2. **File → Open Project** y elegir la carpeta `EstadoOrden`.
3. **Run Project**. La clase principal es `vista.FrmTechRepair`.

## Ejemplo de prueba
Smartphone de 2 horas, sin servicios extra:
- Normal: L 500.00
- Prioritario: L 625.00
- Garantía: L 0.00
