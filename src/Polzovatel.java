import java.util.Random;

/** Один пользователь, который в своём потоке выбирает места и пробует оплатить бронь. */
public class Polzovatel extends Thread {
    private final Zal z;
    private final int p;
    private final int n;

    /**
     * Создаёт поток пользователя.
     * @param z общий зал
     * @param p номер пользователя
     * @param n количество попыток
     */
    public Polzovatel(Zal z, int p, int n) {
        super("user-" + p);
        this.z = z;
        this.p = p;
        this.n = n;
    }

    /** Выбирает случайный ряд и от одного до трёх соседних мест, затем моделирует оплату. */
    @Override
    public void run() {
        Random a = new Random();
        try {
            for (int i = 0; i < n; i++) {
                if (isInterrupted()) return;
                int r = a.nextInt(z.getR()) + 1;
                int m = a.nextInt(Math.min(3, z.getM())) + 1;
                Bron b = z.bron(p, r, m);
                if (b != null) {
                    if (a.nextInt(100) < 75) {
                        Thread.sleep(a.nextInt((int) (z.getT() * 2) + 1));
                        z.oplata(b);
                    } else {
                        System.out.println("Пользователь " + p + ": не подтвердил оплату брони " + b.getI() + ".");
                    }
                }
                Thread.sleep(a.nextInt(31) + 10);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
