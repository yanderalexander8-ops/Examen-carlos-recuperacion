public class EnvioLocal extends Envio {

    private int distanciaKm;

    public EnvioLocal(String codigo, String destinatario, double costoBase, int distanciaKM) {
        super(codigo, destinatario, costoBase);
        this.distanciaKm = distanciaKM;
    }

    public int getdistanciaKM() {
        return distanciaKm;
    }

    public void setdistanciaKM(int distanciaKM) {

        this.distanciaKm = distanciaKM;
    }

    @Override
    public String obtenerDetalles() {
        String resultado = super.obtenerDetalles();
        resultado += "  distanciaKM: " + distanciaKm + "KM";
        return resultado;
    }
    }




