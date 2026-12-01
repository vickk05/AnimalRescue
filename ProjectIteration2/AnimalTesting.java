
public class AnimalTesting {

	public static void main(String[] args) {
		
		Animal animal = new Animal("Victor", "Dog", 160, 5.0);

		System.out.println(animal.getName() + " " + animal.getSpecies() + " " + animal.getWeight() + " " + animal.getDailyFoodAmount());
	}

}

class Animal
{
	// Creating private animal instance variables
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	
	// Create the Animal constructor 
	Animal (String name, String species, double weight, double dailyFoodAmount)
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
				
	}
	
	String getName()
	{
		return name;
	}
	
	String getSpecies()
	{
		return species;
	}
	
	double getWeight()
	{
		return weight;
	}
	
	double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}
}

