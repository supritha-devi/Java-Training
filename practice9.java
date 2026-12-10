import java.util.Scanner;
public class practice9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age:");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your citizenship status:");
        String status = sc.nextLine();
        sc.nextLine();

        if(age >=18){
            System.out.println("You are major!");
            if(status.equals("online")){
                System.out.println("you are eligible to vote!");
            }else{
                 System.out.println("you are not a citizen of India and you are not eligible to vote!");

            }
        }else{
            System.out.println("you are minor and not eligible to vote!");
        }
        sc.close();
    }
    
}
