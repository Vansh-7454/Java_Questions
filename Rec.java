package recursion;

public class Rec {
   
        static void show(int n){
            //base condition
            if(n==0){
                return;
            }
            System.out.println("vansh" + n);
           // n--;
            show(n-1);
            System.out.println("Goel");
            //show(n);
        }
        public static void main(String[] args) {
            show(5);
        }
    }

