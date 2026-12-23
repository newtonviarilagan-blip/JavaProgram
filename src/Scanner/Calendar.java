package Scanner;

public class Calendar {
    public static void main (String[] args){

        var months= 12;
        var day1=365;
        var day2=366;

        var hoursinanormal=day1 *24;
        var hoursinaleap=day2 * 24;
        var minutesnrml=hoursinanormal* 60;
        var minutesleap=hoursinanormal*60;
        long seconds=  minutesnrml * 60;
        long seconds1= minutesleap * 60;

        System.out.println("How many months in a year : "+months);
        System.out.println("how many days in a normal year: "+day1);
        System.out.println("how many days in a leap year?: "+day2);
        System.out.println("how many hours in a normal year: "+hoursinanormal);
        System.out.println("how many hours in a leap year?: "+ hoursinaleap);
        System.out.println("total minutes in a normal year: "+minutesnrml);
        System.out.println("total minutes in a leap year?: "+minutesleap);
        System.out.println("overall total seconds in a normal year: "+seconds);
        System.out.println("overall total seconds in a leap year?: "+seconds1);

    }
}

