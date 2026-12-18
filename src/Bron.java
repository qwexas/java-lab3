/** Временная бронь одного или нескольких соседних мест в одном ряду. */
public class Bron {
    private final long i;
    private final int p;
    private final int r;
    private final int m;
    private final int n;
    private final long t;

    /**
     * Запоминает места, пользователя и срок действия брони.
     * @param i номер брони
     * @param p номер пользователя
     * @param r ряд, начиная с единицы
     * @param m первое место, начиная с единицы
     * @param n количество соседних мест
     * @param t момент окончания брони по System.nanoTime()
     */
    Bron(long i, int p, int r, int m, int n, long t) {
        this.i = i;
        this.p = p;
        this.r = r;
        this.m = m;
        this.n = n;
        this.t = t;
    }

    /** @return номер брони */
    public long getI() { return i; }

    /** @return номер пользователя */
    public int getP() { return p; }

    /** @return номер ряда */
    public int getR() { return r; }

    /** @return первое место */
    public int getM() { return m; }

    /** @return количество мест */
    public int getN() { return n; }

    /** @return момент окончания брони по System.nanoTime() */
    public long getT() { return t; }
}
