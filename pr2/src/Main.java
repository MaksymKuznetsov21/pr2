public class Main {
    public static void main(String[] args) {
        Animal myPet = new Animal("Barsik", 3, true);
        myPet.showInfo();

        myPet.setAge(4);

        System.out.println("Updated age: " + myPet.getAge());
    }
}