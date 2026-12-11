import java.util.Scanner;
public class do_while1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choices;
        do{
            System.out.println("--Menu--");
            System.out.println("--1Icecream--");
            System.out.println("--2cake--");
            System.out.println("--3juice--");
            System.out.println("Enter the choice:");

            choices =sc.nextInt();
            sc.nextLine();
        }while(choices <= 7);
            System.out.println("program exited");
            sc.close();

    }
    
}
