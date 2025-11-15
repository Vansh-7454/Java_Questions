package recursion;

public class PrintTable {
    static void printTable(int num , int range , String result){
        if(range == 0){
            System.out.println(result);
            return;
        }
        //printTable(num, range-1, result);
        String exp = num +"*" +range +"="+( num*range);  
        //printTable(num, range-1, result+exp+"\n");
        printTable(num, range-1 ,exp+"\n"+ result);

    
        
    }
    public static void main(String[] args) {
        printTable(5,10,"");
    }
}

