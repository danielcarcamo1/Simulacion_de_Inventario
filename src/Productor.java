public class Productor implements Runnable {
    private final String nombre;
    private final Inventario inventario;
    private final int operaciones;

    public Productor(String nombre, Inventario inventario, int operaciones) {
        this.nombre = nombre;
        this.inventario = inventario;
        this.operaciones = operaciones;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < operaciones; i++) {
                int cantidad = (int)(Math.random() * 10) + 1; // 1-10 unidades
                inventario.realizarEntrega(cantidad, nombre);

                Thread.sleep((long)(Math.random() * 50));
            }
            System.out.printf("%s completo sus %d entregas%n", nombre, operaciones);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.printf("%s fue interrumpido%n", nombre);
        }
    }
}
