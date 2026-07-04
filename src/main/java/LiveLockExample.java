import java.util.concurrent.atomic.AtomicBoolean;

public class LiveLockExample {
    private static final AtomicBoolean resourceIsFree = new AtomicBoolean(true);

    public static void main(String[] args) {
        Thread worker1 = new Thread(() -> {
            while (true) {
                if (resourceIsFree.compareAndSet(true, false)) {
                    System.out.println("Поток 1 захватил ресурс и работает...");
                    // имитация работы
                    try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
                    resourceIsFree.set(true);
                    break; // для выхода из цикла (иначе бесконечно)
                } else {
                    System.out.println("Поток 1 уступает ресурс");
                    Thread.yield();
                }
            }
        });

        Thread worker2 = new Thread(() -> {
            while (true) {
                if (resourceIsFree.compareAndSet(true, false)) {
                    System.out.println("Поток 2 захватил ресурс и работает...");
                    try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
                    resourceIsFree.set(true);
                    break;
                } else {
                    System.out.println("Поток 2 уступает ресурс");
                    Thread.yield();
                }
            }
        });

        worker1.start();
        worker2.start();
    }
}
