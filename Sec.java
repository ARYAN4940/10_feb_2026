import java.util.Scanner;

public class Sec{
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = reader.nextLine();

        System.out.print("Enter your age: ");
        int age = reader.nextInt();

        int yearsToCentury = 100 - age;

        System.out.println("\nHello, " + name + "!");
        System.out.println("You are " + age + " years old.");
        System.out.println("In " + yearsToCentury + " years, you will be 100!");
        
        reader.close();
    }
}