package OOPs;

public class StaticKeyWord {
    @SuppressWarnings("static-access")
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.schoolName = "JMV";

        Student s2 = new Student();
        System.out.println(s2.schoolName); // it will print JMV due to static variable
    }
}

class Student {
    String name;
    int roll;

    static String schoolName; // isko static isliye banaya gaya kyoki ye sabhi students ke liye same hi rahne wala hai

    void setName(String name) {
        this.name = name;
    }
    String getName() {
        return this.name;
    }
}
