//keyword=> public
//means => jis bhi variable, class or method ke age agar public keyword laga hai to iska matlab hai ki us class, variable, or method ko kahi se bhi access  kiya ja skta hai;

class Student{
    String name="dev";
    int age=20;
}

public class Main{
public static void main(String[]args){
    Student s1 = new Student();
    System.out.println(s1.name);
    System.out.println(s1.age);
}
}

//CONSEPT=> YHA PAR KOI ACCESS MODIFIER NHI LAGA HAI , BUT PHIR BHI HAM STUDENT CLASS SE STUDENT KA KANME OR USKI AGE KO MAIN CLASS ME ACCESS KR PA RHE HAI .

//REASON=> DEFAULT MODIFIER OR SANE PACKAGE

//JAHA PAR KOI ACCESS MODIFIER NHI LAGA HOTA HAI WHAHA PAR DEAFULT MODIFIER LAGA HOTA HAI 
// CLASS STUDENT => ISKA MODIFIER DEAFULT THA
// NAME => ISKA BHI MODIFIER DEAFULT HI THA 
// AGE KA BHI DEFAULT THA 

//???? TO ACCES KAISE HO PA RHE THE 

// ANS=> KIUKI DOND CLASSES(STUDENT OR MAIN) SAME PACKGE ME HAI , SAME PACKAGE MATLAB SAME FOLDER ME HI HAI ISSELIYE HAM STUDENT CLASS KE VARIABLES KO MAIN CLASS ME ACCESS KE PAA RHE THE 

// MyProject/
// │
// └── college/    package 
//     ├── Student.java => package college
//     ├── Teacher.java => package college
//     └── Main.java    => package college