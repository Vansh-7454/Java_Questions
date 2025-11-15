
// public class Threaddemo extends Thread {
//     public static void main(String[] args) {
//          public void run(){
//         //     for(;;){
//         // System.out.println("world");
//         // System.out.println(Thread.currentThread().getName());
//         //     }
//         // }
//         Thread t = new Thread();
//         t.start();
    //     for(int i = 0;i<10;i++){
    //         System.out.println("world");
    //         System.out.println(Thread.currentThread().getName());

    //     } 
        
    // }
    // }

 public class Threaddemo implements Runnable{
    public void run(){
        System.out.println(Thread.currentThread());
    }
   public static void main(String[] args) {
       // System.out.println(Thread.currentThread)
            Threaddemo obj = new Threaddemo();
            Thread t = new Thread(obj,"vansh");
            t.start();
            System.out.println(Thread.currentThread().getName());

   }
        }
     
 
