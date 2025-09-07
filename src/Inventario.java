import java.util.concurrent.atomic.AtomicInteger;

public class Inventario {
    private final AtomicInteger stock;
    private final AtomicInteger entregasRealizadas;
    private final AtomicInteger ventasRealizadas;

    public Inventario(int stockInicial) {
        this.stock = new AtomicInteger(stockInicial);
        this.entregasRealizadas = new AtomicInteger(0);
        this.ventasRealizadas = new AtomicInteger(0);
    }

    // Metodo para realizar entregas (siempre exitoso)
    public void realizarEntrega(int cantidad, String productor) {
        stock.addAndGet(cantidad);
        entregasRealizadas.addAndGet(cantidad);
        System.out.printf("%s: Entregó %d unidades | Inventario: %d%n",
                productor, cantidad, stock.get());
    }
    //Metodo para intentar ventas (puede fallar)
    public boolean intentarVenta(int cantidad, String consumidor) {
        while (true) {
            int actual = stock.get();
            if (actual < cantidad) {
                System.out.printf("%s: Intento vender %d unidades | Sin stock suficiente (%d)%n",
                        consumidor, cantidad, actual);
                return false;
            }

            if (stock.compareAndSet(actual, actual - cantidad)) {
                ventasRealizadas.addAndGet(cantidad);
                System.out.printf("%s: Vendio %d unidades | Inventario: %d%n",
                        consumidor, cantidad, stock.get());
                return true;
            }
        }
    }

    // Getters para reportes
    public int getStock() {
        return stock.get();
    }

    public int getEntregasRealizadas() {
        return entregasRealizadas.get();
    }

    public int getVentasRealizadas() {
        return ventasRealizadas.get();
    }
}