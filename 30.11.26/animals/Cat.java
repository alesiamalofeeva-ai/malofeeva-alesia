package animals;
public class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }
    public void makeSound() {
        System.out.println(getName() + ": Мяу!");
    }
    public boolean play() {
        return spendEnergy(15);
    }
    public void rest() {
        super.rest();
        System.out.println(getName() + " поспала");
    }
    public void printInfo() {
        System.out.println("Кошка");
        super.printInfo();
    }
}