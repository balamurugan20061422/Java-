import java.util.Scanner;
public class problem60{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=100&&a<=999){
            System.out.println("3 digit number");
        }else{
        System.err.println("no 3digit invalid");
    }
    }
}
