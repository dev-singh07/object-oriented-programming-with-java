//variable ek named memory location hota hai jisme ham data ko store krte hai

//java me variable 3 type ke hote hai
// 1. Local Variable
// 2. Instance Variable
// 3. Static Variable

//-------------------------------------------------------------------------------------------------------------------
// 1. Local Variable
// Jo variable kisi method, constructor ya block ke andar declare hota hai, use local variable kehte hain.
// class Student {

//     void study() {

//         int hours = 5;

//         System.out.println(hours);
//     }
// }

//----------------------------------------------------------------------------------------------------------
// 2. Instance Variable
// Jo variable class ke andar declare hota hai, lekin method, constructor ya block ke bahar aur static ke bina hota hai, use instance variable kehte hain.
// class Student {

//     String name;
//     int age;

// }

//---------------------------------------------------------------------------------------------------------
// 3. Static Variable
// Static variable class se belong karta hai, individual object se nahi.

// Example:
// class Student {

//     String name;
//     int age;

//     static String college = "AKTU";
// }


// Maan lo 100 students hain aur sab ek hi college mein padhte hain.

// Har student ka name aur age different hai, lekin college same hai.

// Isliye college ko static banaya.
// Student s1 = new Student();
// Student s2 = new Student();

// s1.name = "Dev";
// s2.name = "Rahul";

// System.out.println(Student.college);


// Output:
AKTU