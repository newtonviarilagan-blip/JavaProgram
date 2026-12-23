package Scanner;
import java.util.Scanner;

public class Calculator {
    public static void main (String[] args){

        Scanner a = new Scanner(System.in);

        int option;
        double result;

        do {
            System.out.println("Welcome to Java Calculator, pick one of the options.");
            System.out.println("\n1. Addition.");
            System.out.println("2. subtraction.");
            System.out.println("3. multiplication.");
            System.out.println("4. Division.");
            System.out.println("5. Modulus.");
            System.out.println("6. Power of.");
            System.out.println("7. Square root.");
            System.out.println("8. NONE.");


            System.out.print("choose my king/queen/they/them: ");
            option = a.nextInt();

            if (option == 8) {
                System.out.println("bye-bye.");
                continue;}

            if (option < 1) {
                System.out.println("invalid.");
                continue;
            }
            if (option > 8) {
                System.out.println("invalid.");
                continue;
            }

            System.out.print("enter the first number: ");
            double num = a.nextDouble();

            System.out.print("enter the second number: ");
            double num1 = a.nextDouble();


            switch (option){
                case 1:
                    result = num + num1;
                    System.out.println("answer: "+ result);
                    break;
                case 2:
                    result = num - num1;
                    System.out.println("answer: "+ result);
                    break;
                case 3:
                    result = num * num1;
                    System.out.println("answer: "+ result);
                    break;
                case 4:
                    if (num1 ==0){
                        System.out.println("invalid");
                    }else {
                        result = num / num1;
                        System.out.println("answer: " + result);
                    }
                    break;
                case 5:
                    if (num1 ==0){
                        System.out.println("that is alway 0 my guy");
                    }else {
                        result = num % num1;
                        System.out.println("answer: " + result);
                    }
                    break;
                case 6:
                    result = Math.pow(num, num1);
                    System.out.println("answer: " + result);
                    break;
                case 7:
                    if (num1 <0){
                        System.out.println("invalid");
                    }else {
                        result = Math.sqrt(num);
                        System.out.println("answer: " + result);
                    }
                    break;

                default :
                    System.out.println("error");

            }
        }while (option != 8);
        a.close();
    }
}

