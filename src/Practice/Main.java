package Practice;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //string builder
        StringBuilder a = new StringBuilder();
        a.append("nice \"shoes\" you have there,");
        a.append("lmao.");
        System.out.println(a);


        //Concat method//
        String b = "hey";
        String c = "!!";
        System.out.println(b.concat(c));


        //Java maths
        int x = 5;  //for math min sample, you can just put the values in the println itself
        int y = 6;
        System.out.println("min: " + Math.min(x, y) + " max: " + Math.max(99.9, 98) + " sqrt: " + Math.sqrt(87));//min,max,square root
        System.out.println("abs : " + Math.abs(-74) + " power of: " + Math.pow(6, 25));//absolute value, power of value
        System.out.println("rounded value: " + Math.round(99.5) + " ceiling: " + Math.ceil(2.4) + " floor: " + Math.floor(2.9));//for rounded numbers
        System.out.println("random num: " + Math.random());//only 0.0 to 1.0
        int RandomNum = (int) (Math.random() * 100); //if you want specific val
        System.out.println(RandomNum);


        //Boolean
        boolean yah = true;
        boolean nah = false;
        System.out.println("yah " + yah + " ,wait nah " + nah + " bruh");

        System.out.println(9999 < 1);
        System.out.println(9 > 4);

        int age = 10;
        int age1 = 99;
        if (age < age1) {
            System.out.println("yep, this is dead");
        } else {
            System.out.println("probably alive..");
        }


        //IF ELSE
        boolean drunk = false;
        if (drunk) {
            System.out.println("pls don't drive.");//no output because it is supposed to be true
        }
        System.out.println("safe to drive.");//instead this will be the output

        int low=2000;
        int high=500;
        if (low == high ){
            System.out.println("then why are they called like that?");
        }else {
            System.out.println("then why are they called like that".toUpperCase());
        }



        //ELSE IF
        int gambling = 3;
        if (gambling==1){
            System.out.println("casual");
        } else if (gambling==2) {
            System.out.println("hmm");
        } else if (gambling==3) {
            System.out.println("you're an addict buddy");
        } else{
            System.out.println("good.");//addict will be prompted, if the value is neither of those, then else println is the catcher
        }

        int positive=1;
        int negative=-1;// this is just an option if you want the negative answer

        if (positive > 0){
            System.out.println("positive number");
        } else if (positive < 0) {
            System.out.println("negative number");
        } else {System.out.println("the number you typed is 0 nice try");}


        //short version if else
        int hour=5;
        System.out.println((hour > 18) ? "morning" : "night");

        int time = 22;
        String message = (time < 12) ? "Good morning."
                : (time < 18) ? "Good afternoon."
                : "Good evening.";
        System.out.println(message);//nested type shi


        //Nested if
        int number=9;
        System.out.println("nope");
        if (number == 9){
            System.out.println("Nice, i guessed it");
        }else {
            System.out.println("wrong again");
        }


        //"&&" (AND) "||" (OR) "!" (NOT)
        int and=5;
        int and1=10;
        int and2=15;
        if (and<and1 && and1>and2){
            System.out.println("both are correct");
        }else {
            System.out.println("there is a wrong answer");
        }

        int or=100;
        int or1=200;
        int or2=500;
        if (or2>or1 || or>or2){
            System.out.println("one is wrong");
        }

        int not=1;
        int not1=2;
        if (!(not<not1)){
            System.out.println("correct");//no output
        }


        //switch
        int months=12;
        switch (months){
            case 1:
                System.out.println("jan");
                break;
            case 2:
                System.out.println("feb");
                break;
            case 3:
                System.out.println("mar");
                break;
            case 4:
                System.out.println("apr");
                break;
            case 5:
                System.out.println("may");
                break;
            case 6:
                System.out.println("jun");
                break;
            case 7:
                System.out.println("july");
                break;
            case 8:
                System.out.println("aug");
                break;
            case 9:
                System.out.println("sep");
                break;
            case 10:
                System.out.println("oct");
                break;
            case 11:
                System.out.println("nov");
                break;
            case 12:
                System.out.println("dec");
                break;
        }

        int day = 3;
        switch (day) {
            case 1:
                System.out.println("Today is Saturday");
                break;
            case 2:
                System.out.println("Today is Sunday");
                break;
            default:
                System.out.println("too bad its weekdays");
        }


        //while loop
        int i = 1;
        while (i <= 5){
            System.out.println(i);
            i++;
        }//put = sign if you want the exact number output like in argument
        System.out.println("the total of cars outside: "+(i-1));

        //do while loop
        int j=5;
        do {
            System.out.println(j);
            j--;
        } while (j >= 0);


        //for loop
        for(int k = 0; k <=5; k++){
            System.out.println(k);
        }

        int digit=10;
        for (int l = 0; l <=10; l++){
            System.out.println(l);//0 to 10
            digit = l;
        }
        System.out.println(digit);//just 10

        for(int even = 0; even <=30; even =even +2){
            System.out.println(even);
        }


        //nested for loop (tricky)
        for (int q =1; q <= 9; q++){
            for (int w=1; w <= 9; w++){
                System.out.print(q * w + " ");
            }
            System.out.println();
        }


        //for each
        String[] names = {"newton"," am"," jan"," and JC"};
        for (String list : names){
            System.out.print(list);
        }


        //break
        for (int int3 = 0; int3 <=9999; int3 = int3 +3){
            if (int3 == 3){
                continue;// it will continue after the output 3
            }
            if (int3 == 54){
                break;//stops the iteration
            }
            System.out.println(int3);
        }


        //Array and array length
        int[] numbers ={1,2,3,4,5,6,7};
        System.out.println(numbers[1]);//the first count in the array is always the 0


        //bitwise
        /*Scanner scan = new Scanner(System.in);

                System.out.print("Enter a number: ");
                int EO = scan.nextInt();

                if ((EO & 1) == 0) {
                    System.out.println(EO + " is EVEN");
                } else {
                    System.out.println(EO + " is ODD");
                }*/

            System.out.println(5 & 4);
            /* 5 is 0101
               4 is 0100
               the AND (&) will always and only reads if the bits has the same '1' value
             the outcome of it is 0100 (the bit value of 4) since they have the same 1s in the third bit.*/

            System.out.println(10 | 40);
            /* 10 is   1010     OR (|) just combines the values of 1s of the both numbers
               40 is 101000
             equals =101010 (bit of 42)
             */

        System.out.println(17 ^ 24);
            /* 17 is 10001      XOR (^) if their bit values are different from each other, it will become = 1
               24 is 11000      vice versa; =0
             equals =01001
             */

        System.out.println(~100);// reverses the bit value

        System.out.println(94 << 10);//Move every bit one position to the left.
        System.out.println(-94 << 10);


        System.out.println(67 >> 4);//Move every bit one position to the right.
        System.out.println(-67 >> 4);

        System.out.println(67 >>> 5);



            }
        }