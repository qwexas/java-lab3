import java.util.Iterator;
import java.util.LinkedHashMap;

public class Zal {
    private final int r;
    private final int m;
    private final long t;
    private final long[][] mas;
    private final LinkedHashMap<Long, Bron> spis = new LinkedHashMap<Long, Bron>();
    private long i;
    private long zap;
    private long bron;
    private long otkaz;
    private long opl;
    private long otmena;

    public Zal(int r, int m, long t) {
        if (r < 1 || r > 100 || m < 1 || m > 100 || t < 50 || t > 60000) {
            throw new IllegalArgumentException("Ряды и места: 1–100. Время брони: 50–60000 мс.");
        }
        this.r = r;
        this.m = m;
        this.t = t;
        mas = new long[r][m];
    }

    public int getR() { return r; }

    public int getM() { return m; }

    public long getT() { return t; }

    public synchronized Bron bron(int p, int r, int n) {
        if (p < 1 || r < 1 || r > this.r || n < 1 || n > m) {
            throw new IllegalArgumentException("Неверные параметры бронирования.");
        }
        proverit();
        zap++;
        int k = 0;
        for (int j = 0; j < m; j++) {
            if (mas[r - 1][j] == 0) k++;
            else k = 0;
            if (k == n) {
                long a = ++i;
                int b = j - n + 1;
                Bron z = new Bron(a, p, r, b + 1, n, System.nanoTime() + t * 1000000L);
                for (int c = b; c <= j; c++) mas[r - 1][c] = -a;
                spis.put(a, z);
                bron++;
                System.out.println("Пользователь " + p + ": бронь " + a + ", ряд " + r
                        + ", места " + (b + 1) + "–" + (j + 1) + ".");
                return z;
            }
        }
        otkaz++;
        System.out.println("Пользователь " + p + ": нет " + n + " соседних мест в ряду " + r + ".");
        return null;
    }

    public synchronized boolean oplata(Bron b) {
        proverit();
        if (b == null) return false;
        if (spis.get(b.getI()) != b) {
            System.out.println("Пользователь " + b.getP() + ": бронь " + b.getI()
                    + " уже недействительна, оплата отклонена.");
            return false;
        }
        for (int j = b.getM() - 1; j < b.getM() - 1 + b.getN(); j++) {
            mas[b.getR() - 1][j] = b.getI();
        }
        spis.remove(b.getI());
        opl++;
        notifyAll();
        System.out.println("Пользователь " + b.getP() + ": бронь " + b.getI() + " оплачена.");
        return true;
    }

    public synchronized void proverit() {
        long t = System.nanoTime();
        boolean est = false;
        Iterator<Bron> a = spis.values().iterator();
        while (a.hasNext()) {
            Bron b = a.next();
            if (t - b.getT() >= 0) {
                for (int j = b.getM() - 1; j < b.getM() - 1 + b.getN(); j++) {
                    mas[b.getR() - 1][j] = 0;
                }
                a.remove();
                otmena++;
                est = true;
                System.out.println("Бронь " + b.getI() + ": время истекло, места освобождены.");
            }
        }
        if (est) notifyAll();
    }

    public synchronized void zhdat() throws InterruptedException {
        while (!spis.isEmpty()) wait();
    }

    public synchronized String otchet() {
        StringBuilder s = new StringBuilder();
        s.append("\nЗал: С — свободно, Б — бронь, П — продано.\nРяд/место");
        for (int j = 1; j <= m; j++) s.append(String.format("%4d", j));
        s.append('\n');
        int sv = 0;
        int br = 0;
        int pr = 0;
        for (int j = 0; j < r; j++) {
            s.append(String.format("%9d", j + 1));
            for (int k = 0; k < m; k++) {
                String a;
                if (mas[j][k] == 0) {
                    a = "С";
                    sv++;
                } else if (mas[j][k] < 0) {
                    a = "Б";
                    br++;
                } else {
                    a = "П";
                    pr++;
                }
                s.append(String.format("%4s", a));
            }
            s.append('\n');
        }
        s.append("\nВсего попыток: ").append(zap);
        s.append("\nСоздано временных броней: ").append(bron);
        s.append("\nОтказов из-за отсутствия соседних мест: ").append(otkaz);
        s.append("\nУспешных бронирований с оплатой: ").append(opl);
        s.append("\nОтмен по истечении времени: ").append(otmena);
        s.append("\nНеуспешных бронирований всего: ").append(otkaz + otmena);
        s.append("\nОсталось действующих броней: ").append(spis.size());
        s.append("\nМест свободно: ").append(sv);
        s.append("\nМест в брони: ").append(br);
        s.append("\nБилетов продано: ").append(pr).append('\n');
        return s.toString();
    }
}
