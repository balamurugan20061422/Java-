import java.util.Scanner;
public class problem54{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        double length=sc.nextDouble();
        double breadth=sc.nextDouble();
        double height=sc.nextDouble();
        double surfacearea=(2*(length*breadth+breadth*height+height*length));
        double volume=length*breadth*height;
      
System.out.println("surfacearea:"+surfacearea);
System.out.println("volume:"+volume);
    }
}