package recursion;

public class NaturalSum {
    static void sumN(int num , int sum){
        if(num==0){
            System.out.println(sum);
            return;
        }
        sum = sum + num;
        sumN(num-1,sum);
    }
    public static void main(String[] args) {
        sumN(5,0);
    }
}
