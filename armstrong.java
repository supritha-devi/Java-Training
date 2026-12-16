import java.util.Scanner;
public class armstrong {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        int original = n ,temp = n,digit,count=0,sum=0;
        while(original != 0){
            original/=10;
            count++;
        }
        while(temp!=0){
            digit= temp%10;
            sum+=Math.pow(digit,count);
            temp/=10;

            
        }
    if(sum!=n || n < 0){
        System.out.println("not armstrong");
    }else{
        System.out.println("armstrong");
    }
    sc.close();


    }
    
}
