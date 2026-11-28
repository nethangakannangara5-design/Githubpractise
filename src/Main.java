public class Main {
    public static void main(String[] args) {
        // Make two objects from ONE class
        Pet milo = new Pet("Milo");
        Pet Luna = new Pet("Luna");

        milo.feed();
        Luna.play();

        milo.showStatus();
        Luna.showStatus();

    }
}
