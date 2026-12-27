//arameterized constructor wo constructor hota hai jisme hum parameters pass karte hain, taaki har object ko different values ke saath initialize kar sakein.

class Student{
    String name;
    int age;
    long roll;

    //parameterized constructor
    Student(String n, int a, int r){
          name=n;
          age=a;
          roll=r;
    }
}

public class Main{
    public static void main(String[]args){
        Student s1 = new Student("dev",20,7477565);
        Student s2 = new Student("deepak",55,8477575);
        Student s3 = new Student("aman",45,13243535);
        Student s4 = new Student("anuj",56,968575);

        System.out.println(s1.name+" "+s1.age+" "+s1.roll);
        System.out.println(s2.name+" "+s2.age+" "+s2.roll);
        System.out.println(s3.name+" "+s3.age+" "+s3.roll);
        System.out.println(s4.name+" "+s4.age+" "+s4.roll);
      


    }
}