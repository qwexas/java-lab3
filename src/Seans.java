public class Seans {
    private final int r;
    private final int m;
    private final int p;
    private final int n;
    private final long t;

    public Seans(int r, int m, int p, int n, long t) {
        if (r < 1 || r > 100 || m < 1 || m > 100 || p < 1 || p > 100
                || n < 1 || n > 1000 || t < 50 || t > 60000) {
            throw new IllegalArgumentException("Ряды, места и пользователи: 1–100; попытки: 1–1000; бронь: 50–60000 мс.");
        }
        this.r = r;
        this.m = m;
        this.p = p;
        this.n = n;
        this.t = t;
    }

    private void stop(Polzovatel[] mas, Kontrol k) {
        boolean pr = Thread.interrupted();
        for (Polzovatel a : mas) a.interrupt();
        k.interrupt();
        for (Polzovatel a : mas) {
            boolean kon = false;
            while (!kon) {
                try {
                    a.join();
                    kon = true;
                } catch (InterruptedException e) {
                    pr = true;
                }
            }
        }
        boolean kon = false;
        while (!kon) {
            try {
                k.join();
                kon = true;
            } catch (InterruptedException e) {
                pr = true;
            }
        }
        if (pr) Thread.currentThread().interrupt();
    }

    public String run() throws InterruptedException {
        Zal z = new Zal(r, m, t);
        Polzovatel[] mas = new Polzovatel[p];
        for (int i = 0; i < p; i++) mas[i] = new Polzovatel(z, i + 1, n);
        Kontrol k = new Kontrol(z);
        System.out.println("Рядов: " + r + ", мест в ряду: " + m + ", пользователей: " + p
                + ", попыток у каждого: " + n + ", время брони: " + t + " мс.");
        k.start();
        try {
            for (Polzovatel a : mas) a.start();
            for (Polzovatel a : mas) a.join();
            z.zhdat();
        } finally {
            stop(mas, k);
        }
        return z.otchet();
    }
}
