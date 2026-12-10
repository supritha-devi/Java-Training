import java.util.Scanner;
public class practice7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the year:");
        int year = sc.nextInt();
        sc.nextLine();

        if(year % 4 ==0 || year % 400 ==0 && year % 100!=0){
            System.out.println("THIS YEAR IS A LEAP YEAR!");

        }else{
             System.out.println("THIS YEAR IS NOT A LEAP YEAR!");

        }
        sc.close();
    }
    
}
