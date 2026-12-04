package modelo;

import java.util.ArrayList;

/**
- Clase contenedora del sistema: implemente aqui la logica.
- Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
- NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {

    private ArrayList<ClaseGrupal> clases;

    public Gimnasio() {
        this.clases = new ArrayList<>();
    }

    private ClaseGrupal buscarCodigo(String codigo) {
        for (ClaseGrupal cod : clases) {
            if (cod.getCodigo().equalsIgnoreCase(codigo)) {
                return cod;
            }
        }
        return null;
    }

    // RF1. Clases grupales - boton "Registrar clase"
    public String registrarClase(String codigo, String nombre, int cupo) {
        if (codigo == null || codigo.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            return "Error: Codigo y Nombre son obligatorios";
        }

        String codigoLimpio = codigo.trim();
        String nombreLimpio = nombre.trim();

        if (buscarCodigo(codigoLimpio) != null) {
            return "Error: el Codigo ya existe";
        }
        if (cupo < 1 || cupo > 30) {
            return "Error: el cupo debe ser entre 1 y 30";
        }

        ClaseGrupal nuevaClase = new ClaseGrupal(codigoLimpio, nombreLimpio, cupo);
        clases.add(nuevaClase);
        return "Clase " + codigoLimpio + " Registrada";
    }

    // RF1. Clases grupales - boton "Ver clases"
    public String verClases() {
        if (clases.isEmpty()) {
            return "No hay clases registradas";
        }

        String hoja = "";

        for (ClaseGrupal claseActual : clases) {
            // 1. Encabezado: codigo, nombre y (cuantos inscritos hay / cupo maximo)
            hoja += claseActual.getCodigo() + " - " + claseActual.getNombre()
                  + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ")\n";

            // 2. Recorrido pequeno para los inscritos de ESTA clase
            hoja += "  Inscritos: ";
            if (claseActual.getInscritos().isEmpty()) {
                hoja += "Ninguno";
            } else {
                int contInscritos = 0;
                for (Socio s : claseActual.getInscritos()) {
                    hoja += s.getNombre();
                    contInscritos++;
                    if (contInscritos < claseActual.getInscritos().size()) {
                        hoja += ", ";
                    }
                }
            }
            hoja += "\n";

            // 3. Recorrido para la lista de espera de ESTA clase en orden
            hoja += "  Lista Espera: ";
            if (claseActual.getListaEspera().isEmpty()) {
                hoja += "Ninguno";
            } else {
                int posicion = 1;
                for (Socio p : claseActual.getListaEspera()) {
                    hoja += posicion + ". " + p.getNombre();
                    if (posicion < claseActual.getListaEspera().size()) {
                        hoja += ", ";
                    }
                    posicion++;
                }
            }

            hoja += "\n\n"; // Espacio en blanco para separar la siguiente clase
        }

        return hoja; // SIEMPRE afuera del for
    }

    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        return "inscribir: sin implementar";
    }

    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        return "cancelar: sin implementar";
    }
}
