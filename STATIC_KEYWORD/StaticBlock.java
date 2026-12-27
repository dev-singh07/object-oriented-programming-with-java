// Static Block – Summary
// - Static block static { } se define hota hai.
// - Class load hone par automatically execute hota hai.
// - Object create karne ki zaroorat nahi hoti.
// - Ek class loader ke liye normally ek baar execute hota hai.
// - Mainly static variables initialize karne ke liye use hota hai.
// - main() method se pehle execute hota hai.
// Execution Order:
// Class Loading
//      ↓
// Static Variable Initialization
//      ↓
// Static Block
//      ↓
// main() Method
// Syntax:
// class Student {

//     static String college;

//     static {
//         college = "AKTU";
//         System.out.println("Static Block");
//     }

//     public static void main(String[] args) {
//         System.out.println(college);
//     }
// }
// Output:
// Static Block
// // AKTU