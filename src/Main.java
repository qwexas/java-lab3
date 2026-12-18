/** Точка входа в консольную симуляцию бронирования билетов. */
public class Main {
    /**
     * Запускает симуляцию с параметрами по умолчанию или пятью числами из командной строки.
     * @param p ряды, места в ряду, пользователи, попытки у каждого, время брони в мс
     */
    public static void main(String[] p) {
        if (p.length != 0 && p.length != 5) {
            System.err.println("Запуск: java -jar lab3.jar [ряды места пользователи попытки время_брони_мс]");
            System.exit(1);
        }
        try {
            int r = 5;
            int m = 10;
            int u = 8;
            int n = 10;
            long t = 400;
            if (p.length == 5) {
                r = Integer.parseInt(p[0]);
                m = Integer.parseInt(p[1]);
                u = Integer.parseInt(p[2]);
                n = Integer.parseInt(p[3]);
                t = Long.parseLong(p[4]);
            }
            Seans s = new Seans(r, m, u, n, t);
            System.out.println(s.run());
        } catch (NumberFormatException e) {
            System.err.println("Параметры должны быть целыми числами.");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Симуляция прервана. Потоки остановлены.");
            System.exit(1);
        }
    }
}
