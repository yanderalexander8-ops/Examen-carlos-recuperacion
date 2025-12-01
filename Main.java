
public class Main {

    public static void main(String[] args) {
        GestorEnvios gestor = new GestorEnvios(4);

        EnvioLocal EnvioLocal1 = new EnvioLocal("123", "jose", 20000, 500);
        EnvioLocal EnvioLocal2 = new EnvioLocal("345", "felip", 10000, 4000);
        EnvioInternacional EnvioInternacional1 = new EnvioInternacional("243", "juanes", 60000, 1000);
        EnvioInternacional EnvioInternacional2 = new EnvioInternacional("654", "lele", 35000, 20000);

        gestor.agregarEnvio(EnvioLocal1);
        gestor.agregarEnvio(EnvioLocal2);
        gestor.agregarEnvio(EnvioInternacional1);
        gestor.agregarEnvio(EnvioInternacional2);

        System.out.println("lista de envios");

        for (int i = 0; i < gestor.getProductos().length; i++) {
            gestor e = gestor.getProductos()[i];
            System.out.println(e.obtenerDetalles());
            total += e.calcularCostoTotal();
        }

    }

}
