//Polymorphism ka meaning hai One thing, many forms.

// Java mein Polymorphism ke do main types hain:
// 1. Compile-time Polymorphism — Method Overloading.
// 2. Runtime Polymorphism — Method Overriding.

// Polymorphism – Method Overloading

//method overloading ka matlab hai ek hi method name se different different kaam hote hai:
// ya same name ke method ko different way me use kr skte hai
// 1. Real-life example
// Maan lo tum ek calculator bana rahe ho.

// Calculator mein add() method hai:
// - 2 integers add karne hain.
// - 3 integers add karne hain.
// - 2 decimal numbers add karne hain.
// Method ka naam same rahega, lekin parameters different honge.

class Calculator{

    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b, int c){
        return a+b+c;
    }

    double add(double a, double b){
        return a+b;
    }
    double add(double a, double b, double c){
        return a+b+c;
    }
}

public class Main{
    public static void main(String[] args) {
        Calculator c1 = new Calculator();
        System.out.println(c1.add(20,10));
        System.out.println(c1.add(20,10,70));
        System.out.println(c1.add(20.0,10.10));
        System.out.println(c1.add(20.0,40.10,50.10));
    }
}