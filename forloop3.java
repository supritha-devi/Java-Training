public class forloop3 {
    public static void main(String[] args){
        for(int i = 1; i <=5 ; i++){
            for(int j = 1; j <= 5 - i; j++){
                System.out.print(" ");
            }    
            for(int k =1 ;k<= 2 * i -1;k++){
                System.out.print("*");
            }
            System.out.println();

            

        }
        for(int m = 4 ;m >= 1 ; m--){
            for(int n = 1; n <= 5 -m ; n++){
                System.out.print(" ");


            }
            for(int p = 1 ;p <= 2*m - 1;p++){
                System.out.print("*");

            }
             System.out.println();
        }
    }
    
}
