import java.util.Scanner;
public class elseif {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the units:");
        int units = sc.nextInt();
        sc.nextLine();

        if(units < 0){
            System.out.println("Invalid input");
        }else if(units <= 100){
            double a = units * 1.5;
            System.out.println("AMOUNT:"+a);

        }else if(units <= 200){
            double b = units * 2.5;
            System.out.println("AMOUNT:"+b);

        }else{
            double c = units * 4;
            System.out.println("AMOUNT:"+c);


        }
        sc.close();
    }
    
}
