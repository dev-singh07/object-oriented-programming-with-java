// now ab ham public keyword ka use krke dekhenge

 class Student{
   public String name="dev";
    private int age=20;
}

public class Public{
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.name);// name access hoga
        System.out.println(s1.age);// but age nhi   
        

    }
}
