package recursion;

public class EvenOddDigit {
    static void countDigit(int num,int countEven,int countOdd){
        if(num == 0){
            System.out.println("Total even" + countEven);
            System.out.println("Total odd" + countOdd);
            return;
        }
        int digit = num%10;
        if(digit%2==0){
            countEven++;
        }else{
            countOdd++;
        }
        countDigit(num/10,countEven,countOdd);
    }
    public static void main(String[] args) {
        countDigit(2897,0,0);
    }
}
