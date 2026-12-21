package Animals;

public class Animal {
	private String name;
	private int energy;

	public Animal(String name, int energy) {
		this.name = name;
		this.energy = Math.min(100, Math.max(energy, 0));
	}

	public Animal(String name) {
		this(name, 50);
	}

	public String getName() {
		return name;
	}

	public int getEnergy() {
		return energy;
	}

	public void feed(int amount) {
		if(amount > 0)
			energy += Math.min(amount, 100 - energy);
	}

	public void rest() {
		feed(10);
	}

	public void makeSound() {
		System.out.println("Животное издаёт звук");
	}

	public void printInfo() {
		System.out.println("Имя: " + name);
        System.out.println("Энергия: " + energy);
	}

	protected boolean spendEnergy(int amount) {
		if(amount > 0 && energy >= amount) {
			energy -= amount;
			return true;
		} else {
			return false;
		}
	}

	public boolean play() {
		return spendEnergy(10);
	}
}
