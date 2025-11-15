public class HalfDiamond {
    public static void main(String[] args) {
        int n = 4;
        for(int row = 1; row<=n ;row++){
            for(int col = 1;col<=n ;col++){
                if(col == row && col == row*n-2){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
