package recursion;
public class CountZeroes {
    static void countZero(int num , int count){
        if(num == 0){
            System.out.println(count);
            return;
        }
        if(num %10==0){
            count++;
           
        }
        countZero( num/10, count);
    }
    public static void main(String[] args) {
        countZero(709010 ,0);
    }
}
