package Exercise4;

public class Dog extends Animal {
    private String breed;

    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age); // calls Exercise4.Animal constructor
        this.breed = breed;
    }
    public String getBreed() {
        return breed;
    }
    public void setBreed(String breed) {
        this.breed = breed;
    }
    @Override
    public String toString() {
        return "Exercise4.Dog - Name: " + getAnimalName() + ", Owner: " + getOwnerName() +
                ", Age: " + getAge() + ", Breed: " + breed;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        Dog other = (Dog) obj;
        return breed.equals(other.breed);
    }
}