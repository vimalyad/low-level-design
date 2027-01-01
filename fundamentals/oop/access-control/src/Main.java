import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        ///  In-built packages
        /**
         1. lang package-: automatically imported
         2. io package :- Input/Output
         3. util package:- Data Structure
         4. applet:- adding dynamic and interactive content in websites
         5. awt:- GUI
         6. net:- networking
         */

        ///  hashCode :- number representation
        /// equals compares two objects (if not specified then compares the hashcode value)
        /// instanceof is used check whether particular is instance of given class

        Student s1 = new Student(99, "Vimal");
        Student s2 = new Student(99, "Vimal");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println((s1.equals(s2) ? "Same" : "Not Same"));
        System.out.println(s1.hashCode());
        System.out.println(s2.hashCode());
    }

    private static class Student {
        String name;
        int marks;

        public Student(int marks, String name) {
            this.marks = marks;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Name: " + name + " & Marks: " + marks;
        }

        @Override
        public int hashCode() {
            int sum = 0;
            for (char ch : this.name.toCharArray()) sum += ch;
            return (1 << sum) + marks;
        }

        @Override
        public boolean equals(Object other) {
            if (this == other) return true;
            if (other == null || other.getClass() != this.getClass()) return false;
            Student student = (Student) other;
            return Objects.equals(student.name, this.name) && this.marks == student.marks;
        }
    }
}
