package Session7;

public class btvn2 {

    static class Student {
        String name;

        Student(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {

        int a = 10;
        int b = a;

        b = 99;
        System.out.println(" Primitive (int)");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        Student s1 = new Student("An");
        Student s2 = s1;

        s2.name = "Bình";
        System.out.println("\n Reference (Student) ");
        System.out.println("s1.name = " + s1.name);
        System.out.println("s2.name = " + s2.name);

        System.out.println("s1 == s2 ? " + (s1 == s2));
    }
}
