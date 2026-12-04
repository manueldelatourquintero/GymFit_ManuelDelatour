package modelo;

import java.util.ArrayList;

/**
- Clase contenedora del sistema: implemente aqui la logica.
- Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
- NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
public class Gimnasio {

    private ArrayList<ClaseGrupal> clases;
    private ArrayList<Socio> socios;

    public Gimnasio() {
        this.clases = new ArrayList<>();
        this.socios = new ArrayList<>();
    }

    private ClaseGrupal buscarCodigo(String codigo) {
        for (ClaseGrupal cod : clases) {
            if (cod.getCodigo().equalsIgnoreCase(codigo)) {
                return cod;
            }
        }
        return null;
    }

    private Socio buscarSocio(String documento) {
        for (Socio s : socios) {
            if (s.getDocumento().equals(documento)) {
                return s;
            }
        }
        return null;
    }

    private int contarClasesInscritas(String documento) {
        int contador = 0;
        for (ClaseGrupal c : clases) {
            if (c.estaInscrito(documento)) {
                contador++;
            }
        }
        return contador;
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
            hoja += claseActual.getCodigo() + " - " + claseActual.getNombre()
                  + " (" + claseActual.getInscritos().size() + "/" + claseActual.getCupo() + ")\n";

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

            hoja += "\n\n";
        }

        return hoja;
    }

    // RF2. Inscribir socio - boton "Inscribir"
    public String inscribir(String documento, String nombre, String plan, String codigoClase) {
        if (documento == null || documento.trim().isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            return "Error: Documento y Nombre son obligatorios";
        }
        if (codigoClase == null || codigoClase.trim().isEmpty()) {
            return "Error: Codigo de clase es obligatorio";
        }

        String docLimpio = documento.trim();
        String nombreLimpio = nombre.trim();
        String codigoLimpio = codigoClase.trim();

        ClaseGrupal clase = buscarCodigo(codigoLimpio);
        if (clase == null) {
            return "Error: " + codigoLimpio + " no existe";
        }

        Socio socio = buscarSocio(docLimpio);
        if (socio != null) {
            if (!socio.getNombre().equalsIgnoreCase(nombreLimpio)) {
                return "Error: el documento " + docLimpio + " es de " + socio.getNombre();
            }
        } else {
            String planLimpio = "";
            if (plan != null) {
                planLimpio = plan.trim().toUpperCase();
            }
            if (!"BASICO".equals(planLimpio) && !"PREMIUM".equals(planLimpio)) {
                return "Error: plan invalido";
            }
            socio = new Socio(docLimpio, nombreLimpio, planLimpio);
            socios.add(socio);
        }

        if (clase.estaInscrito(socio.getDocumento())) {
            return "Error: ya esta inscrito en " + clase.getCodigo();
        }
        if (clase.estaEnEspera(socio.getDocumento())) {
            return "Error: ya esta en lista de espera en " + clase.getCodigo();
        }

        int clasesActuales = contarClasesInscritas(socio.getDocumento());
        if (socio.esBasico() && clasesActuales >= 2) {
            return "Error: plan BASICO con 2 clases";
        }

        if (clase.tieneCupo()) {
            clase.agregarInscrito(socio);
            int totalAhora = clasesActuales + 1;
            String mensaje = "Inscrito (" + clase.getInscritos().size() + "/" + clase.getCupo() + ")";
            if (socio.esBasico() && totalAhora == 2) {
                mensaje += ". " + socio.getNombre() + " ya tiene 2 clases";
            }
            return mensaje;
        } else {
            int posicion = clase.agregarAEspera(socio);
            return "Clase llena: espera, posicion " + posicion;
        }
    }

    // RF3. Cancelar inscripcion - boton "Cancelar inscripcion"
    public String cancelar(String documento, String codigoClase) {
        if (documento == null || documento.trim().isEmpty() || codigoClase == null || codigoClase.trim().isEmpty()) {
            return "Error: Documento y Codigo de clase son obligatorios";
        }

        String docLimpio = documento.trim();
        String codigoLimpio = codigoClase.trim();

        ClaseGrupal clase = buscarCodigo(codigoLimpio);
        if (clase == null) {
            return "Error: " + codigoLimpio + " no existe";
        }

        Socio socio = buscarSocio(docLimpio);
        if (socio == null) {
            return "Error: el socio no existe";
        }

        if (clase.estaEnEspera(docLimpio)) {
            clase.removerDeEspera(docLimpio);
            return socio.getNombre() + " sale de la lista de espera de " + clase.getCodigo();
        }

        if (!clase.estaInscrito(docLimpio)) {
            return "Error: " + socio.getNombre() + " no esta en " + clase.getCodigo();
        }

        clase.removerInscrito(docLimpio);
        String mensaje = socio.getNombre() + " sale.";

        ArrayList<Socio> espera = clase.getListaEspera();
        boolean promovido = false;

        for (int i = 0; i < espera.size(); i++) {
            Socio candidato = espera.get(i);
            int clasesCandidato = contarClasesInscritas(candidato.getDocumento());

            if (candidato.esBasico() && clasesCandidato >= 2) {
                mensaje += " " + candidato.getNombre() + " se salta (2 clases).";
            } else {
                espera.remove(i);
                clase.agregarInscrito(candidato);
                mensaje += " " + candidato.getNombre() + " pasa a inscrito ("
                        + clase.getInscritos().size() + "/" + clase.getCupo() + ")";
                promovido = true;
                break;
            }
        }

        if (!promovido) {
            mensaje += " Nadie pudo ocupar el cupo";
        }

        return mensaje;
    }
}