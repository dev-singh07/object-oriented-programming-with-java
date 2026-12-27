//getter java ka built in method nhi hota ise ham khud banate hai
// getter ek public method hota hai jiska uske krke ham private values ko accress krte hai 
//getter method private values ko return krte hai

class Student{
    private String name="dev";

    public String getName(){
        return "dev singh";
    }
}


public class Getter{
    public static void main(String[] args) {
        Student s1 = new Student();
        System.out.println(s1.getName());
        
    }
}