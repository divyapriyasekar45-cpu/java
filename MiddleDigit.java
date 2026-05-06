import java.util.Scanner;
public class MiddleDigit {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Enter a three digit number:");
        int middle = (n/10)%10;
        if(middle%3 == 0){
            System.out.println("divisible by 3");
        } 
        else {
            System.out.println("Tnot divisible by 3");
        }
        sc.close();
    }
}
