package Exercise4;

public class Main {
    public static void main(String[] args) {
        Animal cat = new Animal("Whiskers", "Alice", 3);
        System.out.println(cat);

        Animal cat2 = new Animal("Whiskers", "Alice", 3);
        System.out.println(cat.equals(cat2));
        System.out.println(cat.equals(new Animal("Buddy", "Bob", 5)));

        try {
            Animal badAnimal = new Animal("X", "Y", -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
        Dog dog = new Dog("Buddy", "Bob", 5, "Labrador");
        System.out.println(dog);

        Dog dog2 = new Dog("Buddy", "Bob", 5, "Labrador");
        System.out.println(dog.equals(dog2));
        System.out.println(dog.equals(cat));
    }
}