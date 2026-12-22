class Animal {
    void eat() {
        System.out.println("Animal is eating" );
    }
}
// 1.Single Inheritance

class Dog extends Animal { 
    void bark() {
    System.out.println(" Dog is barking ");
   } 
}

//Multilevel Inheritance
class Puppy extends Dog {
    void play() {
        System.out.println("Puppy is playing");
            
        }
    }
// Heirarchical Inheritance
class Cat extends Animal {
    void meow() {
        System.out.println(" Cat is meowing ");
    } 
}
   //Multilevel Inheritance using Interfaces 
    interface Printables {
        void print();
    }
interface Showable {
    void show();
}
class Display implements Printables, Showable {
    public void print() {
        System.out.println("Printing...");
    }
     public void show() {
        System.out.println("Showing...");
    }
}
// Main class 
public class Main {
   public static void main(String[] args) {
      System.out.println( "Single inheritance;");
       Dog d = new Dog();
       d.eat();
       d.bark();
           System.out.println( "\nMultilevel inheritance;");
       Puppy p = new Puppy();
       p.eat();
       p.bark();
       p.play();
       
       System.out.println( "\nHierarchical inheritance;");
       Cat c = new Cat();
       c.eat();
       c.meow();

       System.out.println( "\nMultiple inheritance;");
       Display obj = new Display();
       obj.print();
       obj.show();
   }
}
