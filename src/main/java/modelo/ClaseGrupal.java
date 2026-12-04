/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
}