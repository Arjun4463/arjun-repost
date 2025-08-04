import java.util.Scanner;
 
public class ExampleNextInt {
  public static void main(String[]args){
 Scanner scanner = new Scanner(System.in);
 System.out.print("enter an integer: ");
 int number = scanner.nextInt();
 System.out.println("you entered: " + number);
}
}