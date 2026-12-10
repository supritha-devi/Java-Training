import java.util.Scanner;
public class practice6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int number = sc.nextInt();
        sc.nextLine();

        if(number % 2 ==0){
            System.out.println("The given number is a Even nemuber!");
        }else{
            System.out.println("The given number is a Odd number!");
        }
        sc.close();

    }
    
}
