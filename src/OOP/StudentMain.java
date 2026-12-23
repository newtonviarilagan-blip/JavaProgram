package OOP;

public class StudentMain {
    public static void main(String[] args){

        Student student1 = new Student();
        student1.name="Newton";
        student1.age=24;
        student1.studentID="0200111";

        Student student2 = new Student();
        student2.name="Blase";
        student2.age=22;
        student2.studentID="111111";

        Student student3 = new Student();
        student3.name="Andrei";
        student3.age=23;
        student3.studentID="22222";

        student1.intro();
        student2.intro();
        student3.intro();

    }
}

