public class InheritanceDemo {
    public static void main(String[] args) {
        Animal a = new Animal("Unknown");
        a.speak();

        Dog d = new Dog("Rex");
        d.speak();
        d.fetch();

        Animal poly = new Dog("Buddy");
        poly.speak(); // still calls Dog.speak() at runtime
    }
}

class Animal {
    String name;
    Animal(String name) { this.name = name; }
    void speak() { System.out.println(name + " makes a sound."); }
}

class Dog extends Animal {
    Dog(String name) { super(name); }
    @Override
    void speak() { System.out.println(name + " says: Woof!"); }
    void fetch() { System.out.println(name + " fetches the ball."); }
}
