//multilevel inheritance me ek class dusri class ko inherit krti hai or teesri class us dusri class ko inherit krti hai

//grandparent => parent => child

class Employee{
    String name;
    int id;
    int salary;

    void showDetails(){
        System.out.println("employee details");
        System.out.println(" name of employee "+name);
        System.out.println(" id of employee "+id);
        System.out.println(" salary of employee "+salary);
    }
}

class Developper extends Employee{
    String programmingLanguage;
    String roll;

    void developperDetails(){
        System.out.println(" developper information");
        System.out.println("programming language of developper "+programmingLanguage);
        System.out.println("roll of developper "+roll);
    }
}

class SeniorDevelopper extends Developper{
     String nameofSenior;
     String experience;
     void reviewCode(){
        System.out.println("senior developper is reviewing code");
        System.out.println("senior developper ka experience "+experience);
        System.out.println("senior developper ka name "+nameofSenior);
     }
}

public class Main{
    public static void main(String[] args) {
        SeniorDevelopper s1 = new SeniorDevelopper();
        //employee information
        s1.name="dev singh";
        s1.id=1254;
        s1.salary=12000;
        s1.showDetails();;

        //developper details
        s1.programmingLanguage="java";
        s1.roll="backend";
        s1.developperDetails();

        //senior developper details
        s1.nameofSenior="deepak";
        s1.experience="2 years";
        s1.reviewCode();

        
    }
}