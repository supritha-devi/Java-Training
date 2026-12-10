import java.util.Scanner;

public class practice10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int number = sc.nextInt();
        sc.nextLine();

        if(number >= 0){
            System.out.println("input received sucessfully!");
            if(number > 0){
                System.out.println("The given number is postive number");

            }else{
                System.out.println("The given number is neither postive number nor negative number!");
            }
        }else{
            System.out.println("The given number is negative number ");
        }
        sc.close();
    }
    
}
