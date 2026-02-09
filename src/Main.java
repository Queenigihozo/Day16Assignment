public class Main {
    public static void main(String[] args) {

        Animal generic = new Animal("Generic");
        Dog dog = new Dog("Buddy");
        Cat cat = new Cat("joxy");
        Bird bird = new Bird("pretty");

        System.out.println(" Sounds");
        generic.makeSound();
        dog.makeSound();
        cat.makeSound();
        bird.makeSound();

        System.out.println("\n Bird Action");
        bird.fly();

        System.out.println("\n runtime");
        Animal ref = new Bird("BirdRef");
        ref.makeSound();
    }
}
