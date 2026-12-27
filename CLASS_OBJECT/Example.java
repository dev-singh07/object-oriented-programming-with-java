package CLASS_OBJECT;
//class is blueprint(template ) od an object .
//jaise maan lo hame ek student ki class hai
// ab  har ek student ka name , age , roll number or marks honge.
// har ek student study krege,class attend krega oe exma dega.

// so class kisee bhi objec ki property ans uske behaviour ko define krti haii ya uska structure batai hai ki object kaie hoga kya karege.

// jaise student class me name, age, roll ye sab properties hai student hi or study krna , class attend krna , exam dena ye uske student ke behaviour hai.

class Student{
    String name;//property 1
    int age;//property 2
    long rollNumber;//property 3

    void study(String name){   //behaviour 1
        System.out.println(   name+" is  studying");
    }
    
    void attendClass(String name){ //behaviour 2
        System.out.println(   name+" can attend the class");
    }

}

public class Example{

    public static void main(String[]args){
        Student s1 = new Student();//object 1 phla stuedent
        s1.name="DEV";
        s1.age=20;
        s1.rollNumber=1234567890;

        Student s2 = new Student();//object 2 dusra student
        s2.name="Deepak ";
        s2.age=55;
        s2.rollNumber=1234567891;

        s1.study(s1.name);
        s2.study(s2.name);


    }
    
}
// working od this code
// yha student class me 3 properties hai name, age, rollNumber or 2 behaviour hai study() and attendClass(). inko instance variable and instance method yaa fields bolte hai.

// ab inko hame main class me access krna hai to hame student class ka object create krna padega . 
// jis class ka object create krna hota hai us class ke name se hi object create jrte hai.


// Student s1 = new Student(); ye phle object hai. iske 3 part hai 
// 1. Student = class name -> isko reference type bolte hai
// 2. s1 = object name -> isko reference variable bolte hai
// 3. new Student() = object creation -> isko object bolte hai ye heap memory me ek new object create krta hai


// object ko value assign krne le liye ham dot operator ka use krte hai (.)

// 6. Interview Questions with Answers
// Q1. What is a class in Java?

// A class is a blueprint or template used to create objects. It defines variables and methods.

// Q2. What is an object?

// An object is an instance of a class that has state and behaviour.

// Q3. What is the difference between class and object?
// Class	Object
// Blueprint	Instance
// Logical definition	Runtime entity
// Defines structure	Holds actual state
// Student	Dev (student object)
// Q4. Where are objects stored in Java?

// Objects are generally allocated in heap memory.

// Q5. Can we create multiple objects from one class?

// Yes. One class can create multiple independent objects.

// Q6. What happens if we create an object but don't initialize its instance variables?

// Java assigns default values:
// Data type	Default value
// int	0
// double	0.0
// boolean	false
// char	\u0000
// Reference types	null
// Q7. Can we create an object without using new?

// Yes. For example, through reflection, cloning or deserialization. But new is the most common way.