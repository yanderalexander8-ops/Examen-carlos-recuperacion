public class Envio {
    
    private String codigo;
    private String destinatario;
    private double costoBase;

    public Envio(String codigo, String destinatario, double costoBase) {

        this.codigo = codigo;
        this.destinatario = destinatario;
        this.costoBase = costoBase;
    }

    public String getcodigo() {
        return codigo;
    }

    public String getdestinatario() {
        return destinatario;
    }

    public double getcostoBase() {
        return costoBase;
        
     }

     public void setdestinatario(String destinatario) {
        this.destinatario = destinatario;
}
public void setCostoBase(double costoBase) {
        this.costoBase = costoBase;

}

public String obtenerDetalles() {
        return "Código: " + codigo +
               "  destinatario: " + destinatario+
               "  Costo Base: " + costoBase;
    }

}