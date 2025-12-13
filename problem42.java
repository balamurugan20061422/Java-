import java.util.Scanner;
public class problem42{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        if(a%2==0){
            if(a%3==0)
                System.out.println("even 3divisible ");
                else
                System.out.println("even not divisble by 3");
            }else{
            System.out.println("odd");
        }
    }
}




