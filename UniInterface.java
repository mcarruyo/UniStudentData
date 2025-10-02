/*
 * This program displays personal and academic information about a student 
 * and an undergrad student. Methods like getName() and toString() are overriden
 * and called in main class. There is an aditional piece of information which is
 * the change of age and major, which is also printed in main class. An interface
 * and two subclasses are used to be overriden in each subclass.
 */

interface Person {
    String getName();
    String toString();
}

class Student implements Person {
    protected String name;
    protected int age;
    protected String major;

    public Student(String name, int age, String major) {
        this.name = name;
        this.age = age;
        this.major = major;
    }

    @Override
    public String getName() {
        return name + ", FIU student";
    }

    @Override
    public String toString() {
        return "Student (Person) " + name + ", FIU student " + age + " years old, majors in " + major;
    }
}

class UndergradStudent extends Student {
    private String hobby;

    public UndergradStudent(String name, int age, String major, String hobby) {
        super(name, age, major);
        this.hobby = hobby;
    }

    public void setMajor(String newMajor) {
        String major = this.major;
        this.major = newMajor;
        System.out.println("UndergradStudent " + name + ", FIU student, has changed major from " + major + " to " + newMajor);
    }

    public void setAge(int newAge) {
        int age = this.age;
        this.age = newAge;
        System.out.println("Undergraduate Student " + name + ", FIU student, has changed age from " + age + " to " + newAge);
    }

    @Override
    public String toString() {
        return "UndergradStudent (Student) (Person) " + name + " , FIU student, " + age + " years old, majors in " + major + ", likes " + hobby;
    }

    public void addHobby(String newHobby) {
        this.hobby += " and " + newHobby;
        System.out.println("UndergradStudent (Student) (Person) " + name + " , likes " + hobby);
    }
}

public class UniInterface {
    public static void main(String[] args) {
        Student student = new Student("Harry", 20, "Marketing");
        UndergradStudent undergradStudent = new UndergradStudent("Jessie", 18, "Political Science", "Reading");

        System.out.println(student.getName());
        System.out.println(student.toString());

        System.out.println(undergradStudent.getName());
        System.out.println(undergradStudent.toString());
        undergradStudent.setMajor("Communications");
        undergradStudent.setAge(19);
        undergradStudent.addHobby("Joining new clubs");

    }
}