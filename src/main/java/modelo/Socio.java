package modelo;

public class Socio {

    private String documento;
    private String nombre;
    private String plan;

    public Socio(String documento, String nombre, String plan) {
        this.documento = documento;
        this.nombre = nombre;
        this.plan = plan;
    }

    public String getDocumento() {
        return documento;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPlan() {
        return plan;
    }

    public boolean esBasico() {
        return "BASICO".equalsIgnoreCase(this.plan);
    }
}