import java.util.Scanner;
public class ExampleNextLine{
 public static void main(String[] args){
  Scanner scanner = new Scanner(System.in);
  System.out.print("enter a full sentence: ");
  String sentence = scanner.nextLine();
  System.out.println("you entered: " + sentence);
}
}