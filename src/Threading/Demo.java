package Threading;


class Demo extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {

        Demo t1 = new Demo();
        Demo t2 = new Demo();

        t1.start();
        t2.start();

        System.out.println(Thread.currentThread().getName());
    }
}
