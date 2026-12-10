import java.util.Scanner;
public class user_input {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your age:");
        int age = sc.nextInt();

        System.out.println("Enter your mark:");
        int mark = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your favourite subject:");
        String subject =sc.nextLine();

        System.out.println("name:"+name);
        System.out.println("age:"+age);
        System.out.println("mark:"+mark);
        System.out.println("subject:"+subject);
        



        sc.close();

    }
    
}
