package OOPs;

public class Constructor {
    public static void main(String[] args) {
        // below three lines represent the concept of constructor overloading
        // Student s1 = new Student(); 
        // Student s2 = new Student("Shradha");
        // Student s3 = new Student(123);
        // System.out.println(s1.name);

        // for copy constructor
        Student s1 = new Student();
        s1.name = "Shradha";
        s1.roll = 456;
        s1.password = "abccd";
        s1.marks[0] = 100;
        s1.marks[1] = 90;
        s1.marks[2] = 80;

        Student s2 = new Student(s1); // s2 mein s1 ki saari properties copy kar diya
        s2.password = "xyz"; 

        s1.marks[2] = 100; // deep constructor use karne se s2.marks ka value update nahi hogi means s2.marks[2] = 80 print hoga

        for(int i=0; i<3; i++) {
            System.out.println(s2.marks[i]);
        }
    }
}

class Student {
    String name;
    int roll;
    String password;
    int marks[];

    // shallow copy constructor
    // Student(Student s1) {
    //     marks = new int[3];
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;
    // }

    // deep copy constructor
    Student(Student s1) {
        marks = new int[3];
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0; i<marks.length; i++) {
            this.marks[i] = s1.marks[i];
        }
    }

    // Non parameterized constructor or default constructor
    Student() {
        marks = new int[3];
        System.out.println("Constructor is called...");
    }

    //Parameterized Constructor
    Student(String name) {
        marks = new int[3];
        this.name = name;
    }
    Student(int roll) {
        marks = new int[3];
        this.roll = roll;
    }
}
