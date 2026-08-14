class Impresora {

    private static Impresora instancia;

    private Impresora() {
    }

    public static Impresora getInstancia() {

        if (instancia == null) {
            instancia = new Impresora();
        }

        return instancia;
    }

    public void imprimir(String documento) {
        System.out.println("Imprimiendo: " + documento);
    }
}


public class singelton {

    public static void main(String[] args) {

        Impresora impresora1 = Impresora.getInstancia();
        Impresora impresora2 = Impresora.getInstancia();

        impresora1.imprimir("Tarea de Java");

        System.out.println(impresora1 == impresora2);
    }
}