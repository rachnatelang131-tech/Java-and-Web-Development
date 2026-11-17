package Threading;



public class Demo2 extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                System.out.println(Thread.currentThread().getName() + " " + i);
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        Demo2 t1 = new Demo2();
        Demo2 t2 = new Demo2();

        t1.start();
        t2.start();
    }
}
