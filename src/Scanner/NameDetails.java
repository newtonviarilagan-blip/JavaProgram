package Scanner;
import java.util.Scanner;

public class NameDetails {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int age, day , year;
        String month, address;


        System.out.print("What is your Name: ");
        String name = s.nextLine();

        System.out.print("How old are you?: ");
        age = s.nextInt();

        System.out.print("Birthdate data");
        System.out.println("---------------------------------------------");

        System.out.print("Month: ");
        month = s.next();

        System.out.print("Day: ");
        day = s.nextInt();

        System.out.print("What year you were born?: ");
        year = s.nextInt();

        System.out.print("And your address: ");
        address =s.next();

        System.out.println("Your data");
        System.out.println("---------------------------------------------");
        System.out.println("your name is: "+name+".");
        System.out.println("and your "+age+" years old.");
        System.out.println("your birthday is: "+ month +" "+day+" "+year+".");
        System.out.println("And you live in "+address+".");

    }
}

