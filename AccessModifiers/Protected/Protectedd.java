//protected modifier values ya data ya methods ko same class, same package or different package ki sub class se acces provide karat hai

//same class se acccess

class Student{
    protected String name="dev";
}
public class Protectedd{
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1); //reference
        System.out.println(s1.name);//values
    }
}

//---------------------------------------------------------------------------------------------------------------

// access fron different pacakges------------------------------------------------
//Important: Different package mein protected access ke liye inheritance zaroori hai.
  

//   2. Different Package Example (Inheritance)
// Maan lo:
// MyProject
// │
// ├── college
// │   └── Student.java
// │
// └── school
//     └── Main.java


// Student.java
// package college;

// public class Student {
//     protected String name = "Dev";
// }


// Main.java
// package school;

// import college.Student;

// public class Main extends Student {

//     public static void main(String[] args) {

//         Main obj = new Main();

//         System.out.println(obj.name); // Dev
//     }
// }


// Yahan Main ne Student ko inherit kiya hai (extends Student).
