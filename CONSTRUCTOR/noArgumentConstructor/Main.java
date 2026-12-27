//no argument constructor me koi parameter nhi hota .

class Student{
    String name;
    int age;
    long roll;
//no argument constructor
Student(){
      System.out.println("constructor called");
      name="dev singh";
      age=20;
      roll=22762483;
    }
}

public class Main{
    public static void main(String[]args){


        Student s1 = new Student();
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.roll);
    }
}



// 1. JVM loads classes

// 2. main() starts

// 3. Student s1 = new Student()

// 4. Object created in Heap

// 5. Student() constructor called

// 6. name = Dev, age = 20

// 7. Constructor completes

// 8. Print s1.name → Dev

// 9. Print s1.age → 20

// 10. Program ends