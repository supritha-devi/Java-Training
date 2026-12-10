import java.util.Scanner;

public class nestedif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark =sc.nextInt();
        sc.nextLine();

        if(mark > 50){
            System.out.println("you have passed!");
            if(mark >= 90){
                System.out.println("Grade A");

            }else{
                System.out.println("Grade B");

            }
        }else{
            System.out.println("you are failed");
        }
        sc.close();
    }
    
}
