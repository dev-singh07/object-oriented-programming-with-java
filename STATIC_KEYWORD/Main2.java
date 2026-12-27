//yha ham static method ke bare me janenge
// static method ko ham class name se call krte hai

class Calculator{

    //static method
    static int add(int a, int b){
        System.out.println(" add method called by classname");
        return a+b;
    }

    //not static method
    
    void Show(){
        System.out.println();

        System.out.println("not static method call through the class object");
        System.out.println();
    }
    
}

public class Main2{
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        //calling non static method through class ke object se 
        c1.Show();

        // now we are calling static method through class name
       System.out.println( Calculator.add(10,20));

    }
}
//-------------------------------------------------------------------------------------------------------

// Static method	                                              Non-static method
// Class se belong karta hai                                   	Object se belong karta hai
// Object ke bina call ho sakta hai	                            Object ke through call hota hai
// Directly instance members access nahi kar sakta	           Static aur instance dono access kar sakta hai
// this use nahi kar sakta	                                   this use kar sakta hai






//-----------------important-----------------------------------------------------------------------

// class Student {

//     String name = "Dev";

//     static void college() {
//         System.out.println(name);  ye error dega kiuki static method non static instance ko cannot access

//     }

//     void display() {
//         System.out.println(name); ye acces kr lega
//     }
// }

//----------------------------------------------------------------------------------------------------------

// Important interview concept
// Static method directly non-static variable ko access kyun nahi kar sakta?
