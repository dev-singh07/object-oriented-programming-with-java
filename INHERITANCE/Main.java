//Inheritance is a mechanism in Java through which one class acquires the properties and behaviours (variables and methods) of another class.

//ISME CHILD CLASS PARENT CLASS KE PROPERTY(VARIABLES) OR METHOD(BEHAVIOUR) KO ACCESS KRTI HAI
//PURPOSE=> PARENT CLASS ME LIKHE HUE VARIABLE OR METHOD CHILD CLASS ACCES KR SKTI HAI , HAME DOBARA METHODS OR PROPERTIES NHI LIKKHNI PADTI HAI

//PARENT CLASS KO BASE CLASS OR SUPER CLASS KAHTE HAI
//CHILD CLASS KO DERIVED CLASS YA SUBCLASS KHATE HAI

class Employee{
    String name;
    int employeeId;
    double salary;

    void showDetails(){
        System.out.println("name of employee "+name);
        System.out.println("id of employee "+employeeId);
        System.out.println("salary of employee "+salary);
    }
}
class Developper extends Employee{
    String  programmingLanguage;
    void writeCode(){
        System.out.println("developper is writing code");
    }
}

public class Main{
    public static void main(String[] args) {
        // Employee e1 = new Employee();
        // e1.name="devsingh";
        // e1.employeeId=37363;
        // e1.salary=12000;
        // e1.showDetails();

        //developper class se employee ki properties access kr sakte hai bina employee class ke object banaye bina
        Developper d1 = new Developper();
        d1.name="dev singh"; //ye parent class ki property 1
        d1.employeeId=18282;//ye parent class ki property 2
        d1.salary=12000;//ye parent class ki property 3

        d1.showDetails();// ye parent classs ka behaviour (method)

        d1.programmingLanguage="java";//ye child class ki property
        d1.writeCode();//ye child class ka method

    }
}

