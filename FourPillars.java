public class FourPillars {
    
    // 1. ABSTRACTION & ENCAPSULATION
    abstract static class Animal {
        private String name;  // encapsulation: private field
        
        public Animal(String name) { this.name = name; }
        public String getName() { return name; }  // getter
        public void setName(String name) { this.name = name; }  // setter
        
        abstract void sound();  // abstraction: method abstrak
        public void sleep() { System.out.println(name + " sleeping"); }
    }
    
    // 2. INHERITANCE & 3. POLYMORPHISM
    static class Dog extends Animal {
        public Dog(String name) { super(name); }
        @Override void sound() { System.out.println(getName() + ": Woof!"); }
        @Override public void sleep() { System.out.println(getName() + " sleeping in dog house"); }
    }
    
    static class Cat extends Animal {
        public Cat(String name) { super(name); }
        @Override void sound() { System.out.println(getName() + ": Meow!"); }
    }
    
    public static void main(String[] args) {
        // POLYMORPHISM: referensi Animal ke objek Dog & Cat
        Animal dog = new Dog("Buddy");
        Animal cat = new Cat("Kitty");
        
        // Abstraction: panggil method tanpa tahu implementasi
        dog.sound();  // Buddy: Woof!
        cat.sound();  // Kitty: Meow!
        
        // Inheritance & Polymorphism: method sama, hasil beda
        dog.sleep();  // Buddy sleeping in dog house
        cat.sleep();  // Kitty sleeping
        
        // Encapsulation: akses private field via getter
        System.out.println("Names: " + dog.getName() + ", " + cat.getName());
        dog.setName("Max");
        System.out.println("New name: " + dog.getName());
    }
}
