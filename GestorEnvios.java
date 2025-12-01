
public class GestorEnvios {

    private Envio[] envios;
    private int contador;

    public GestorEnvios(int contador) {
        this.contador = contador;
        envios = new Envio[contador];
        contador = 0;
    }

    public void agregarEnvio(Envio e) {
        envios[contador] = e;
        contador += 1;
    }

    public Envio[] getProductos() {
        return envios;
    }
}
