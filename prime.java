import java.util.Scanner;
public class prime {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int i;
        System.out.println("Enter the Number:");
        int n = sc.nextInt();
        sc.nextLine();
        

        if(n <=1){
            System.out.println("not prime");
           

        }else{
            for(i =2;i<n/2;i++){
                if(n%i==0){
                    System.out.println("not prime"); 
                    break;                   
                }
            }
            if(i>n/2){
                System.out.println("Not Prime");
            }
        }
        sc.close();
        


    }
    
}
