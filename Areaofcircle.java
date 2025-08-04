import java.util.Scanner;
public class Areaofcircle
{
public static void main(String[]args)
{

System.out.println("The Area of Circle is");
float pi = 3.14;
Scanner sc = new Scanner(System.in);
System.out.println("Enter Radius of Circle");
float r = sc.nextFloat();
float area = pi*r*r;

System.out.println(area);

}
}