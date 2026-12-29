//multiple inheritance me ek child class ek se jyada parent classes ko inherit krti hai 
// matlab ek  child class ek se jyada parent class ke property or methods ko access krti hai isem ham multiple inheritance kahte hai

//NOTE: java classes ke through possible nhi hai
// isme ham interface ka use krte hai classes ke sath tab jake multiple inheritance hota hai


//Real-world example lete hain: Smartphone

// Socho ek smartphone mein do independent capabilities hain:
// 1. Camera – Photo click karna.
// 2. Music Player – Music play karna.
// Ab Smartphone ko dono capabilities chahiye

// class Camera {
//     void takePhoto() {
//         System.out.println("Photo clicked");
//     }
// }

// class MusicPlayer {
//     void playMusic() {
//         System.out.println("Music playing");
//     }
// }

// class Smartphone extends Camera, MusicPlayer { // class Smartphone extends Camera, MusicPlayer yha error dega
//      //kiuki java compiler se samajh nhi paege or ye allow hi nhi krta hai 
//      // ek class se multiple inheritance java support hi nhi krta hai 
//      //inseeliye ham yha class nhi interface ka use karenge
// }

// public class Main{
//     public static void main(String[] args) {
//         System.out.println();
//     }
// }

//--------------by using interface-------------------------------------------------------

package INHERITANCE.MULTIPLEINHERITANCE;

// First Interface
interface Camera {

    String name = "PX-90:70MP";

    void takePhoto();
}

// Second Interface
interface MusicPlayer {

    void playMusic();
}

// Child Class implementing both interfaces
class Smartphone implements Camera, MusicPlayer {

    @Override
    public void takePhoto() {
        System.out.println("Camera clicks photo");
    }

    @Override
    public void playMusic() {
        System.out.println("Music is playing");
    }

    void showDetails() {
        System.out.println("Camera: " + Camera.name);
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Smartphone phone = new Smartphone();

        phone.takePhoto();
        phone.playMusic();
        phone.showDetails();
    }
}
// 1. Interface mein: Methods declare karte hain, unki body nahi likhte (normal abstract methods ke case mein).
// 2. Implementing class mein: Un methods ki body likhte hain using @Override.
// 3. Properties: Interface ke variables by default public static final hote hain, yani constants.