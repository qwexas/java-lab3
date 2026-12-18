/** Запускает пользователей, ждёт окончания бронирований и собирает отчёт. */
public class Seans {
    private final int r;
    private final int m;
    private final int p;
    private final int n;
    private final long t;

    /**
     * Запоминает параметры симуляции.
     * @param r количество рядов от 1 до 100
     * @param m количество мест в ряду от 1 до 100
     * @param p количество пользователей от 1 до 100
     * @param n попыток у каждого пользователя от 1 до 1000
     * @param t время брони от 50 до 60000 мс
     * @throws IllegalArgumentException если параметры вне допустимых границ
     */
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

    /**
     * Останавливает потоки и дожидается их завершения, сохраняя признак прерывания.
     * @param mas потоки пользователей
     * @param k поток проверки броней
     */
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

    /**
     * Запускает новую симуляцию. Перед отчётом ждёт оплаты или истечения всех броней.
     * @return итоговое состояние зала и статистика
     * @throws InterruptedException если ожидание симуляции прервано
     */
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
