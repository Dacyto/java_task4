public class DeadlockExample {
    private static final Object RESOURCE_A = new Object();
    private static final Object RESOURCE_B = new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (RESOURCE_A) {
                System.out.println("Поток 1 захватил A");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
                synchronized (RESOURCE_B) {
                    System.out.println("Поток 1 захватил B");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (RESOURCE_B) {
                System.out.println("Поток 2 захватил B");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
                synchronized (RESOURCE_A) {
                    System.out.println("Поток 2 захватил A");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}