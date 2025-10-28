public class ConcurrenciaRunnable implements Runnable {
    private String mensaje;
    private int iteraciones;

    public ConcurrenciaRunnable(String mensaje) {
        this.mensaje = mensaje;
        this.iteraciones = 1;
    }

    public ConcurrenciaRunnable(String mensaje, int iteraciones) {
        this.mensaje = mensaje;
        this.iteraciones = iteraciones;
    }

    @Override
    public void run() {
        String nombreHilo = Thread.currentThread().getName();
        for (int i = 1; i <= iteraciones; i++) {
            System.out.println("[" + nombreHilo + "] Iteración " + i + ": " + mensaje);
            try {
                Thread.sleep(500); // Pausa de 500ms entre iteraciones
            } catch (InterruptedException e) {
                System.err.println("Hilo interrumpido: " + e.getMessage());
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("[" + nombreHilo + "] Finalizado");
    }

    public static void main(String[] args) {
        System.out.println("=== Inicio del programa de concurrencia ===\n");
        
        // Crear tres objetos Runnable con distintos mensajes e iteraciones
        Runnable tarea1 = new ConcurrenciaRunnable("Hola desde el hilo 1", 3);
        Runnable tarea2 = new ConcurrenciaRunnable("Hola desde el hilo 2", 3);
        Runnable tarea3 = new ConcurrenciaRunnable("Hola desde el hilo 3", 2);

        // Crear y arrancar tres hilos con nombres personalizados
        Thread hilo1 = new Thread(tarea1, "Hilo-1");
        Thread hilo2 = new Thread(tarea2, "Hilo-2");
        Thread hilo3 = new Thread(tarea3, "Hilo-3");

        // Establecer prioridades
        hilo1.setPriority(Thread.MAX_PRIORITY);
        hilo2.setPriority(Thread.NORM_PRIORITY);
        hilo3.setPriority(Thread.MIN_PRIORITY);

        // Iniciar los hilos
        long startTime = System.currentTimeMillis();
        hilo1.start();
        hilo2.start();
        hilo3.start();

        try {
            // Esperar a que todos los hilos terminen
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            System.err.println("Error esperando hilos: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
        
        long endTime = System.currentTimeMillis();
        System.out.println("\n=== Todos los hilos han terminado ===");
        System.out.println("Tiempo total de ejecución: " + (endTime - startTime) + "ms");
    }
}
