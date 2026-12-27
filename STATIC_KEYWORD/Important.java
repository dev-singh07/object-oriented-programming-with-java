// static method directly non static members ko access nhi kr skta 
// non-static method methods directlt nonstatic members , instance vairables ko access kr skya hai

// class Student{
//     String name;
//     int age;

//     //static method
//     static void print(){
//         System.out.println(" direct access of instance variables is prohibited");
//         System.out.println(name);//error  direct access not alowed
//         System.out.println(age);//error  direct access not alowed
//     }
// }

// public class Important{
//     public static void main(String[] args) {
//         Student s1 = new Student();
//         s1.name="dev singh";
//         s1.age=20;

//    Student s2 = new Student();
//         s2.name="deepak";
//         s2.age=30;

//         Student.print();
//     }
// }


//-----------------------------------now solution------------------------------------------------------

//ham static method se non sttaic instance variables ko directlty access nhi kr sakte kiuki static method puri class ka hota hai, or ek class ke andar bhut sare objects ho sakte hai or ham static method ko class name se call krte hai to ye kaise pata chale ki kis object ke liye call kr rhe hai , iseeliye direct access nhi kr skte

// to iska solution ye hai ki ham static method me us object ko hi pass karenge as a argument , call krte time , or us object ko method me as a parameter accept karenge.
//jisse current object ke instance variables ko acess kar paenge.


class Student{
    String name;
    int age;

    //static method se access
    static void Access(Student obj){
        System.err.println(obj.name);
        System.err.println(obj.age);
    }

}
public class Important{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        s1.name="dev";
        s1.age=20;

        s2.name="deepak";
        s2.age=30;

        //for first object
        System.out.println(" for first object");
        Student.Access(s1);
        //for second object
        System.out.println(" for second object");
        Student.Access(s2);

    }
}