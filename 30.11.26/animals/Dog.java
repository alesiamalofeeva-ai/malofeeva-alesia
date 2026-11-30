package animals;
public class Dog extends Animal{
	public Dog(String name, int energy){
		super(name, energy);
	}
    public void makeSound() {
        System.out.println(getName() + ": Гав!");
    }
    public boolean play() {
        return spendEnergy(20);
    }
    public void printInfo() {
        System.out.println("Собака");
        super.printInfo();
    }
}