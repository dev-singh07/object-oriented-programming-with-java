//this keyword koi rocketscience nhi hai ye bas instance variable or constructor paramater me difference batata hai bas.

// ye current intialize ho rhe instance variable ko point krta hai bas . ki haaa ab instace variable me ye value assign ho rhi hai

// class Student{
//     String name;
//     int  age;
//     Student(String n,int a){
//         name=name;
//         age=age;     //yhi prblem ko solve krta hai this keyword
//     }
// }

class Student{
    String name;
    int  age;
    Student(String name,int age){
        this.name=name;         ///by using this keyword
        this.age=age;          // agr this use na krka ho to instance variable or constructor parameter ke name chage kr do kaaam ho jaega
    }
}


public class Main{
    public static void main(String[]args){
         Student s1 = new Student("devsingh",20);
         System.out.println(s1.name);
         System.out.println(s1.age);
    }
}