//current class ke method ko call krna 

class Student{
    String name;
    int age;

    Student(String name, int age){
        this.name=name;
        this.age=age;
    }

    void display(){
        System.out.println(this.name);
        System.out.println(this.age);
    }

    void show(){
        System.out.println(" display function call hua");
        this.display();
    }
}

public class Use1{
    public static  void main(String[]args){
    Student s1 = new Student("dev singh",20);
     s1.show();
     System.out.println(s1.name);
     System.out.println(s1.age);

    }
}

