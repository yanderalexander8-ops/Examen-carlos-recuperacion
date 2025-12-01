
public class EnvioInternacional extends Envio {

    private double impuestoAduana;

    public EnvioInternacional(String codigo, String destinatario, double costoBase, double impuestoAduana) {
        super(codigo, destinatario, costoBase);
        this.impuestoAduana = impuestoAduana;
    }

    public double getimpuestoAduana() {
        return impuestoAduana;
    }

    public void setimpuestoAduana(double impuestoAduana) {
        this.impuestoAduana = impuestoAduana;
    }

    @Override
    public String obtenerDetalles() {
        String resultado = super.obtenerDetalles();
        resultado += "  Impuesto Aduana: " + impuestoAduana + "Impuesto";
        return resultado;
    }



}