package recursion;

public class StrongNumber {
     static void fact(int num,int result){
          if(num==1){
               return;
          }
          fact(num-1,result*n);
     } 
     static void strongNum(int num,int digit,int sum){
          if(num==0){
               return;
          }
          digit = num%10;
          sum = sum + fact(digit);
          num = num/10;
     }
      if(sum == num){
          System.out.println("Strong Number");
        }else{
          System.out.println("Not Strong Number");
        }
}
   public static void main(String[] args) {
         fact(145,0);
        strongNum(145,0,0);

   }

