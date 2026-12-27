// private modifier ka matlab hai ki us particular class , variable, methods , ya construcot ko us particular class le anadr hi access kiya ja skta hai

//java me top-class ko private nhi ban skte 

// sirf inner class ko hi ham private bana skte hai

class Student{ //ham is class ko private nhi bana skte kiuki ye top-class hai
    private String name="dev singh";//private access
    private int age    =20; // private access

    void display(){
        System.out.println(name);
        System.out.println(age);
    }
}

public class Private{
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.display();//alowed
        System.out.println(s1.name);//not allowed
        System.out.println(s1.age);//now allowed
    }
}

