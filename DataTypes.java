public class DataTypes {
    int h;     // instance variable - object creation time init
    static int h2;  // class variable - class load time init
    public static void main(String[] args) {
        System.out.println(Integer.MAX_VALUE);
        System.out.println(h2);    // output 0
        int x = 99;  // local variable has to initialize by own
        var a =100;
        var b = 20.90;
        //constants
        final int MAX = 100; // ALL CAPS
        // MAX =200;    
    }
}
