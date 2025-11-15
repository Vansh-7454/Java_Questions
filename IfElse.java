import java.util.Scanner;
public class IfElse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("enter first number");
        int num1 = scanner.nextInt();
        System.out.println("enter second number");
        int num2 = scanner.nextInt();
        System.out.println("enter third number");
        int num3 = scanner.nextInt();
        if(num1>num2){
            if(num1>num3){
                System.out.println("first greatest");
            }
            else{
                System.out.println("third greatest");
            }
        }
        else{
            if(num2>num3){
                System.out.println( "second greatest");
            }else{
                System.out.println( "third greatest");
            }
        }
        scanner.close();
        }
        
    }

