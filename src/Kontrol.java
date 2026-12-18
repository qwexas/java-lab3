public class Kontrol extends Thread {
    private final Zal z;

    public Kontrol(Zal z) {
        super("kontrol");
        this.z = z;
    }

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
