import java.util.Scanner;

public class HelloWorld{
    public static void main(String[] args){
        System.out.print("Enter your name here: ");

        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println(name);
        System.out.println("I am learning java because it is used to be very nice from the beginning every big software are made by it.");
        System.out.println("In my career I want to become a professional backend developer or Java developer.");
    }
}
