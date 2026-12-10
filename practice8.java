import java.util.Scanner;
public class practice8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value:");
        int a = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter b value:");
        int b = sc.nextInt();
        sc.nextLine();

        if(a > b){
            System.out.println("a is the largest number when compared to b!");
        }else{
            System.out.println("b is the largest number when compared to a!");

        }
        sc.close();


    }
    
}
