public class AlternatePrinter {
    private static final Object lock = new Object();
    private static boolean printOne = true; // true – печатаем "1", false – "2"

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (!printOne) {
                        try { lock.wait(); } catch (InterruptedException ignored) {}
                    }
                    System.out.println("1");
                    printOne = false;
                    lock.notify();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (printOne) {
                        try { lock.wait(); } catch (InterruptedException ignored) {}
                    }
                    System.out.println("2");
                    printOne = true;
                    lock.notify();
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
