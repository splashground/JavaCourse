import java.util.Scanner;

public class Main {
  public static void main(String[] args){
    System.out.println("Введите свое имя!");
    
    Scanner scan = new Scanner(System.in);
    String name = scan.nextLine();
    
    System.out.println("Привет, " + name);
  }
}