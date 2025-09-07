public class Consumidor implements Runnable{
    private final String nombre;
    private final Inventario inventario;
    private final int operaciones;

    public Consumidor(String nombre, Inventario inventario, int operaciones) {
        this.nombre = nombre;
        this.inventario = inventario;
        this.operaciones = operaciones;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < operaciones; i++) {
                int cantidad = (int)(Math.random() * 8) + 1; // 1-8 unidades
                inventario.intentarVenta(cantidad, nombre);

                Thread.sleep((long)(Math.random() * 50));
            }
            System.out.printf("%s completó sus %d intentos de venta%n", nombre, operaciones);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf("%s fue interrumpido%n", nombre);
        }
    }
}
