public class Dog {
    private String name; // each Dog obj gets its own name

    // Contructor: runs when you write new Dog("...")
    public Dog(String name) {
        this.name = name;
    }

    // Non-Static: needs a particular dog bc it uses the specific dog's name.
    public void bark() {
        System.out.println(name + " says woof!");
    }

    // Static: needs no dog bc everuthing the method uses comes in through the `( )`
    public static int toHumanYears(int dogYears) {
        return dogYears * 7;
    }

    public static void main(String[] args) {
        // Static: class name before the dot, no obj needed.
        System.out.println(Dog.toHumanYears(3));

        // Non-Static method: make the objects first, then we put the obj before the dot.
        Dog zire = new Dog("Zire");
        Dog koa = new Dog("Koa");

        zire.bark();
        koa.bark();

        // Dog.bark(); // won't compile: which dog should bark?

        /*
        * Static: three dog years is 21 whichever dog you
        * mean, so you ask the class: Dog.toHumanYears(3)
        *
        * Non-static: barking depends on which dog,
        * so you ask an object: rex.bark(). The method
        * is the same, but each object has its own name.
        */
    }
}