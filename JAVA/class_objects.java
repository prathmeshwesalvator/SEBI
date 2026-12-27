
class Student {

    String name;
    int age;

    public void printInfo() {
        System.out.println("My name is " + this.name + " of age " + this.age + " ");
    }

    Student(Student stu2) {
        this.name = stu2.name;
        this.age = stu2.age;
    };

    Student() {
    }
}

public class class_objects {

    public static void main(String[] args) {

        Student stud1 = new Student();
        stud1.name = "Prathmesh";
        stud1.age = 21;

        Student stu2 = new Student(stud1);
        stu2.printInfo();
    }
}