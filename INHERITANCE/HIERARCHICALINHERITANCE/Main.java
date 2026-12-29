//One parent → Multiple children

class Employee {

    String name;
    double salary;

    void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Developer extends Employee{
      String programmingLanguage;
      void writeCode(){
        System.out.println("developer ki programmig language "+programmingLanguage);
       
      }
}

class Designer extends Employee{
    String designTool;
    void createDesign(){
        
        System.out.println("tool of designer "+designTool);
    }
}

public class Main{
    public static void main(String[] args) {
        //developper ka onject 
        Developer d1 = new Developer();
                  d1.name="devsingh";
                  d1.salary=30000;
                  d1.programmingLanguage="java";
                  d1.showDetails();
                  d1.writeCode();
        
        //designer class ka object
        Designer d2 = new Designer();
                 d2.name="deepak";
                 d2.salary=20000;
                 d2.designTool="Figma";
                 d2.showDetails();
                 d2.createDesign();

    }
}