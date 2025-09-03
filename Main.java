import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in); 

    System.out.print("Enter your name: ");
    String name = input.nextLine();

    System.out.print("Enter your age: ");
    int age = input.nextInt();
    input.nextLine(); // NOTE take in the extra new line value

    System.out.print("Enter any word: ");
    String any = input.next();
    input.nextLine();

    System.out.print("Enter a decimal: ");
    double d1 = input.nextDouble();
    input.nextLine();

    System.out.print("Enter another decimal: ");
    float d2 = input.nextFloat();
    input.nextLine();

    System.out.print("Enter true or false: ");
    boolean bl = input.nextBoolean();
    input.nextLine();

    System.out.print("Enter a number: ");
    long n1 = input.nextLong();
    input.nextLine();

    System.out.print("Enter a 2nd number: ");
    short n2 = input.nextShort();
    input.nextLine();

    System.out.print("Enter a number from -128 to 127: ");
    byte n3 = input.nextByte();
    input.nextLine();




    System.out.println("Name: " + name);
    System.out.println("Age: " + age);
    System.out.println("Any: " + any);
    System.out.println("Decimal 1: " + d1);
    System.out.println("Decimal 2: " + d2);
    System.out.println("True or false: " + bl);
    System.out.println("Number 1: " + n1);
    System.out.println("Number 2: " + n2);
    System.out.println("Number 3: " + n3);

    input.close();
  }
}