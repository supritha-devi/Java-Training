import java.util.Scanner;
public class practice5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value:");
        int a = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter b value:");
        int b = sc.nextInt();
        sc.nextLine();
        

        System.out.println("Enter c value:");
        int c = sc.nextInt();
        sc.nextLine();
        

        if ((a > b ) && (a > c)){
            System.out.println("a is the largest number");

        }else if((b > a) && (b > c)){
            System.out.println("b is the largest number");

        }else{
            System.out.println("c is the largest number");
        }
        sc.close();





    }
    
}
