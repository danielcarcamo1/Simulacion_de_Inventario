import  java.util.concurrent.*;
public class Main {

    private static final int OPERACIONES_POR_HILO = 100;

    public static void main(String[] args) throws InterruptedException {
        //Configuracion
        int inventarioInicial = 50;
        int hilosProductores = 3;
        int hilosConsumidores = 5;

        //Crear inventario compartido
        Inventario inventario = new Inventario(inventarioInicial);

        System.out.println("= SISTEMA DE INVENTARIO =");
        System.out.printf("Inventario inicial: %d%n", inventarioInicial);
        System.out.printf("Hilos productores: %d%n", hilosProductores);
        System.out.printf("Hilos consumidores: %d%n", hilosConsumidores);
        System.out.printf("Operaciones por hilo: %d%n%n", OPERACIONES_POR_HILO);

        //Crear pool de hilos
        ExecutorService pool = Executors.newFixedThreadPool(hilosProductores + hilosConsumidores);

        //Crear y ejecutar productores
        for (int i = 0; i < hilosProductores; i++) {
            Productor productor = new Productor(
                    "Productor-" + (i+1), inventario, OPERACIONES_POR_HILO
            );
            pool.execute(productor);
        }

        //Crear y ejecutar consumidores
        for (int i = 0; i < hilosConsumidores; i++) {
            Consumidor consumidor = new Consumidor(
                    "Consumidor-" + (i+1), inventario, OPERACIONES_POR_HILO
            );
            pool.execute(consumidor);
        }

        //Cerrar pool y esperar
        pool.shutdown();
        if (!pool.awaitTermination(30, TimeUnit.SECONDS)) {
            pool.shutdownNow();
        }

        //Reporte final
        System.out.println("= REPORTE FINAL =");
        System.out.printf("Inventario inicial: %d%n", inventarioInicial);
        System.out.printf("Total entregas realizadas: %d%n", inventario.getEntregasRealizadas());
        System.out.printf("Total ventas realizadas: %d%n", inventario.getVentasRealizadas());
        System.out.printf("Inventario final: %d%n", inventario.getStock());

        //Verificacion
        int calculado = inventarioInicial +
                inventario.getEntregasRealizadas() -
                inventario.getVentasRealizadas();
        System.out.printf("Verificación: %d + %d - %d = %d%n",
                inventarioInicial,
                inventario.getEntregasRealizadas(),
                inventario.getVentasRealizadas(),
                calculado);
    }
}