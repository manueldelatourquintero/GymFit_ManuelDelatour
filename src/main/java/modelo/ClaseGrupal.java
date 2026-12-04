package modelo;

import java.util.ArrayList;

public class ClaseGrupal {

    private String codigo;
    private String nombre;
    private int cupo;
    private ArrayList<Socio> inscritos;
    private ArrayList<Socio> listaEspera;

    public ClaseGrupal(String codigo, String nombre, int cupo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.cupo = cupo;
        this.inscritos = new ArrayList<>();
        this.listaEspera = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCupo() {
        return cupo;
    }

    public ArrayList<Socio> getInscritos() {
        return inscritos;
    }

    public ArrayList<Socio> getListaEspera() {
        return listaEspera;
    }

    public boolean tieneCupo() {
        return inscritos.size() < cupo;
    }

    public boolean estaInscrito(String documento) {
        for (Socio s : inscritos) {
            if (s.getDocumento().equals(documento)) {
                return true;
            }
        }
        return false;
    }

    public boolean estaEnEspera(String documento) {
        for (Socio s : listaEspera) {
            if (s.getDocumento().equals(documento)) {
                return true;
            }
        }
        return false;
    }

    public void agregarInscrito(Socio s) {
        inscritos.add(s);
    }

    public int agregarAEspera(Socio s) {
        listaEspera.add(s);
        return listaEspera.size();
    }

    public void removerInscrito(String documento) {
        for (int i = 0; i < inscritos.size(); i++) {
            if (inscritos.get(i).getDocumento().equals(documento)) {
                inscritos.remove(i);
                return;
            }
        }
    }

    public void removerDeEspera(String documento) {
        for (int i = 0; i < listaEspera.size(); i++) {
            if (listaEspera.get(i).getDocumento().equals(documento)) {
                listaEspera.remove(i);
                return;
            }
        }
    }
}