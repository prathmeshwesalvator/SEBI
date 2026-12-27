package oops;

// Method overriding -> run time polymorphism
// Method overloading -> compile time polymorphism

class Student {

    String name;
    int age;

    public void printInfo(String name) {
        System.out.println(name);
    }

    public void printInfo(int age) {
        System.out.println(age);
    }

    public void printInfo(String name, int age) {
        System.out.println(name + " & " + age);
    }
}

public class polymorphism {
    public static void main(String[] args) {
        Student stud = new Student();
        stud.name = "Prathmesh";
        stud.age = 21;

        stud.printInfo(stud.age);
        stud.printInfo(stud.name);
        stud.printInfo(stud.name, stud.age);

    }
}