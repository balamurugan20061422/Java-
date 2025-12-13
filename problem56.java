import java.util.Scanner;
public class problem56{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double  radius=sc.nextDouble();
        double height=sc.nextDouble();
        double surfacearea=2*3.14*radius*height+2*3.14*radius*radius;
        double volume=3.14*radius*radius*height;
        System.out.println("surfacearea:"+surfacearea);
        System.out.println("volume:"+volume);
    }
}