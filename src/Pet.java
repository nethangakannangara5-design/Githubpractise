public class Pet {
    // Attributes: the pet's data (private = hidden)
    private String name;
    private int hunger = 5;
    private int happiness = 5;

    // Constructor: runs when a new pet is created
    public Pet(String name) {
        this.name = name;
    }

    // Methods: what every pet can do
    public void feed() {
        hunger = Math.max(0, hunger - 2);
        System.out.println(name + " ate some food. Yum!");
    }

    public void play() {
        happiness += 2;
        hunger += 1;
        System.out.println(name + " played with a ball");
    }

    public void showStatus() {
        System.out.println(name + " -> Hunger: " + hunger + ", Happiness: " + happiness);
    }
} // end of class Pet

