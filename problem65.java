import java.util.Scanner;
public class problem65{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b =sc.nextInt();
        int sum=a+b;
        System.out.println(sum);
        if(sum%2==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }

    }
}