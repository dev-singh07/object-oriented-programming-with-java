// default constructor java compiler ke dwara hi provide kiya jata hai.
//matlab agar ham constructor na banaye jo java compiler khu hi deafult constructor provide kr deta hai jo instace varivale ki deafult value se objects ko initialise kr deta hai

 

class Student{
    String name;
    int roll;
}
public class Main{
    public static void main(String[]args){
        Student s1 = new Student();
        System.out.println(s1.name);
        System.out.println(s1.roll);

    }
}