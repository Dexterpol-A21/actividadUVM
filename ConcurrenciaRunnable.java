public class ConcurrenciaRunnable implements Runnable {
    private String mensaje;

    public ConcurrenciaRunnable(String mensaje) {
        this.mensaje = mensaje;
    }

    @Override
    public void run() {
        System.out.println(mensaje);
    }

    public static void main(String[] args) {
        // Crear dos objetos Runnable con distinto mensaje
        Runnable tarea1 = new ConcurrenciaRunnable("Hola desde el hilo 1");
        Runnable tarea2 = new ConcurrenciaRunnable("Hola desde el hilo 2");

        // Crear y arrancar dos hilos
        Thread hilo1 = new Thread(tarea1);
        Thread hilo2 = new Thread(tarea2);

        hilo1.start();
        hilo2.start();

        try {
            hilo1.join();
            hilo2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
