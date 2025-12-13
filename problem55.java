import java.util.Scanner;
public class problem55{
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            //double a=sc.nextDouble();
            double radius=sc.nextDouble();
            double surfacearea=4*3.14*radius*radius;
            double volume=(4.0/3.0)*3.14*radius*radius*radius;
            System.out.println("surfacearea:"+surfacearea);
            System.out.println("volume:"+volume);

    }
}
