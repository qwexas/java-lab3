/** Отдельный поток автоматически освобождает неоплаченные места после истечения срока. */
public class Kontrol extends Thread {
    private final Zal z;

    /**
     * Создаёт поток проверки броней.
     * @param z общий зал
     */
    public Kontrol(Zal z) {
        super("kontrol");
        this.z = z;
    }

    /** Проверяет брони с паузой 20 мс до остановки потока. */
    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                z.proverit();
                Thread.sleep(20);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
