//java me members(varaibles/methods) do type ke hote hai
//1: ya th static honge (static keyword laga hota hai )
//2: ya to non static honge(koi static keyword nhi laga hota hai)

//static member puri class ka membre hota hai ,har ek object ke liye  ststic member same hota hai
//static member kiuki class se beling krta hai to ise class name se hi access krte hai
//ye shared copy hota hai

// --------------------yha ham static variable ke bare me janenge---------------------------//

class Student{
   String name;
   long rollNumber;

   static String college="AKTU";

   Student(String name, long rollNumber){
         
        this.name=name;
        this.rollNumber=rollNumber;
   }

}

public class Main{
    public static void main(String[] args) {
        Student s1 = new Student("dev",9338844);
        Student s2 = new Student("deepak",837363);
        Student s3 = new Student("aman",771424);

        System.out.println(s1.name);
        System.out.println(s1.rollNumber);
        System.out.println(Student.college);
        System.out.println(s2.name);
        System.out.println(s2.rollNumber);
        System.out.println(Student.college);
        System.out.println(s3.name);
        System.out.println(s3.rollNumber);
        System.out.println(Student.college);


    }
}

// - Static = One shared copy for the class.
// - Non-static = Separate copy for every object.
//Non-static members bhi class ke hi members hote hain, lekin unki separate copy har object ke liye banti hai.

//---------------------important---------------------------------------------------------------\
// - name aur rollNo instance variables hain.
// - college static variable hai.
// - Static variable ki ek shared copy class ke liye hoti hai.
// // - Static variable ko class name se access karna preferred hai.