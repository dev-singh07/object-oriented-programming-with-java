//ab ham baat karenge run time poly morphism.
// isme same method rhta hai but different implementation kr dete hai,
// isko overriding bolte hai 
//isme inheritance use hota hai
//child class parent class ke method ko override kr deti hai

class Parent{
    void show(){
        System.out.println(" parent  class ka mathod");
    }
}

class Child extends Parent{
    @Override
    void show(){
        System.out.println("child class ka mathod");
    }
}

public class Main2{
    public static void main(String[] args) {
        Parent p1 = new Child();
        p1.show();
    }
}