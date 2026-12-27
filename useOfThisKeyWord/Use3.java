// ham current obkect ko dusre methos me pass krna
//Iska use tab hota hai jab ek object ko doosre method ya class ke method tak pass karke uski properties aur methods access karwani hon.

// Example: Student object ko Teacher method mein pass karna, taaki Teacher us student ka data access kar sake.

class Student{
    String name;
    long roll;
    int age;

    //constructor
    Student(String name, long roll, int age){
        this.name=name;
        this.roll=roll;
        this.age=age;
    }

    //method 1 teacher method;
    void teacher(Student object){
        System.out.println("name "+ object.name);
        System.out.println("roll "+ object.roll);
        System.out.println("age "+ object.age);
    }

    //method 2 student method
    void student(){
        System.out.println("now we will share student obj on teacher method");
        teacher(this);
    }
}

public class Use3{
    public static void main(String[]args){
        Student s1 = new Student("dev singh",3764645,20);
        Student s2 = new Student("deepak ",37622245,23);
        Student s3 = new Student("ankit ",376464325,22);
        
        s1.student();
        s2.student();
        s3.student();
        
    }
}