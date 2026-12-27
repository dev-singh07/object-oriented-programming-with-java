//setter bhi getter ki tarah koi builtin method nhi hota 
//ye ham khud banate hai jisse ham provate  values ko condition ke according change kr skte hai

class Student{
    private String name="dev singh";
    private int age    = 20;

    //getter methods 
    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    //setter methods

    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }
}

public class Setterr{
    public static void main(String[] args) {
        Student s1 = new Student();
        //old name or age 
        System.out.println("before changing");
        System.out.println(s1.getName());
        System.out.println(s1.getAge());

        ///now we are going to change the name and age
        System.out.println("after changing");
         s1.setName("tha batman");
         s1.setAge(19);

         //we are going to print changed values

         System.out.println(s1.getName());
         System.out.println(s1.getAge());

    }
}
