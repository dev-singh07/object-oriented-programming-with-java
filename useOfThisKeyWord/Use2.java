//same class ke another constructor ko call kr sakte hai

class Student{
    String name;
    int roll;

    //first constructor
    Student(){
        this("dev");
        
        System.out.println("this is our first constructor");
        System.out.println("called when object is created in Use2 class(main class)");
        
    }

    //second constructor
    Student(String name){
        this.name=name;
       
        System.out.println(this.name);
       

    }
}

public class Use2{
    public static void main(String[] args) {
        Student s1 = new Student();

    }
}

//very very very important=> this() constructor ke andar ka fisrt statemet hone chaiye
//hamne uper student class me do constructor banaye hai , or une se phle non parameterized hai or dusra parameterized hai . now ham phle wale constructor se dusre bale constructor ko call kr rhe hai to notice kro ki this("dev") sabse phla statement hai us bolck ka ,  uske baad other line statements likhe hai, agar ham this("dev") ko second ya thid statemnt bna de to seocnd constructor kabhi call hi nhi hoga .

//REASON=Jab ek constructor doosre constructor ko call karta hai, toh Java chahta hai ki pehle doosra constructor apna initialization complete kare, uske baad current constructor ka remaining code execute ho