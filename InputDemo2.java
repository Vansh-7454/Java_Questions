// Scanner is a buffer not use only take input
import java.util.Scanner;
public class InputDemo2 {
    public static void main(String[] args) throws Exception {
        //Scanner scanner = new Scanner(new File(""))
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter age");
        int age = scanner.nextInt();
        // int wordcount = 0;
        // while(scanner.hasNext()){
        //     wordcount++;
        //     System.out.println(scanner.next());
        // }
        // System.out.println(wordcount);
         System.out.println(age);
        scanner.close();
}
    }


// public class SwapDigitWithPos {
//     public static void main(String[] args) {
//         int num = 15324;
//         int position = 0;
//         int sum = 0;
//         while (num > 0) {
//             position++;
//             int lastDigit = num % 10;
//             sum = sum + position * (int) Math.pow(10, lastDigit - 1);
//             num = num / 10;
//         }
//         System.out.println(sum);

//     }
// }