public class Main {
    public static void main(String[] args) {
        Zoo myZoo = new Zoo("My Zoo", "Tunis");

        Animal lion = new Animal("Felidae", "Lion", 5, true);
        Animal tiger = new Animal("Felidae", "Tiger", 4, true);
        Animal elephant = new Animal("Elephantidae", "Elephant", 10, true);

        myZoo.addAnimal(lion);
        myZoo.addAnimal(tiger);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(lion); // duplicate test

        myZoo.displayAnimals();

        System.out.println("Searching for Tiger: index = " + myZoo.searchAnimal(tiger));
        System.out.println("Removing Lion: " + myZoo.removeAnimal(lion));

        myZoo.displayAnimals();

        Zoo zoo2 = new Zoo("Zoo2", "Sousse");
        zoo2.addAnimal(new Animal("Canidae", "Wolf", 3, true));

        Zoo biggerZoo = Zoo.comparerZoo(myZoo, zoo2);
        System.out.println("Zoo with more animals: " + biggerZoo);


    }

}