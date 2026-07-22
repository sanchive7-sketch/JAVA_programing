package day6;

class Animal{
    void eat() {
        System.out.println("Animal is eating");
    }
    
    void sleep() {
        System.out.println("Animal is sleeping");
    }
}
public class animalclass {
    
    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        myAnimal.eat();
        myAnimal.sleep();
    }
    
}
