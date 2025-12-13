import java.util.Scanner;
public class problem63{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int last=a%10;
        System.out.println(last);
            if(last%3==0){
                System.out.println("divisible by 3");
            }else
            System.err.println("not divisible by 3");

        }
    }
