public class JoinDemo extends Thread {
    public void run() {
        for (int i = 1; i <= 1; i++) {
            System.out.println(Thread.currentThread().getName() +" " + i);
            try {
                Thread.sleep(50); 
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        JoinDemo t1 = new JoinDemo();
        JoinDemo t2 = new JoinDemo();
        JoinDemo t3 = new JoinDemo();

        t1.setName("alpha");
        t2.setName("beta");
        t3.setName("gamma");

        t1.start();
        try {
            t1.join();
        } catch (Exception e) {
            System.out.println(e);
        }
        t2.start();

        t3.start();
    }
}
