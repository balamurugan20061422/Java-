import java.util.Scanner;
public class problem66{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int first=a;
        while(first>=10){
            first=first/10;
        }
        System.out.println(first);
        
        if(first%2==0){
            System.out.println("even");
        }else{
            System.out.println("odd");}
        
    }
}

