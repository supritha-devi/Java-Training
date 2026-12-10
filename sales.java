import java .util.Scanner;
public class sales {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the amount:");
        int amount = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter the membership status:");
        String status = sc.nextLine();

        if(amount >=5000){
            if(status.equals("premium")){
                int a = amount * 20/100;
                int balance_a =amount - a;
                System.out.println("YOUR TOTAL AMOUNT:" + balance_a);
            }else{
                int b =amount * 10/100;
                int balance_b = amount - b;
                System.out.println("YOUR TOTAL AMOUNT:" + balance_b);
            }
        }else{
            if(amount >=2000){
                int c = amount * 5/100;
                int balance_c = amount - c;
                System.out.println("YOUR TOTAL AMOUNT:" + balance_c);
            }else{
                System.out.println("NO DISCOUNT");
            }
        }
        sc.close();


    }
    
}
