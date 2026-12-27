//curent object ko return krne me
class Student{
    String name;
    int roll;
    
     //constructor
     Student(String name){
        this.name=name;
     }

     Student getStudent(){
        return this;
     }
}

public class Use4{
   public static void main(String[] args) {
      Student s1 = new Student("dev singh");
      
      Student name=s1.getStudent();
      System.out.println(name.name);
   }
}