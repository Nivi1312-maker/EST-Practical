class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPersonInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    String studentId;

    Student(String name, int age, String studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    void displayStudentInfo() {
        displayPersonInfo();
        System.out.println("Student ID: " + studentId);
    }
}

interface Research {
    void researchTopic();
}

class GraduateStudent extends Student implements Research {
    String thesisTitle;

    GraduateStudent(String name, int age, String studentId, String thesisTitle) {
        super(name, age, studentId);
        this.thesisTitle = thesisTitle;
    }

    public void researchTopic() {
        System.out.println("Research Topic: " + thesisTitle);
    }

    void displayGraduateInfo() {
        displayStudentInfo();
        researchTopic();
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        GraduateStudent gs = new GraduateStudent("Neha", 22, "S1023", "Machine Learning in Healthcare");
        gs.displayGraduateInfo();
        GraduateStudent obj = new GraduateStudent("Aman", 24, "S1025", "Agriculture");
        obj.displayGraduateInfo();
    }
}
