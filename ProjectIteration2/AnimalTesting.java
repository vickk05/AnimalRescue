
public class AnimalTesting {

	public static void main(String[] args) {
		
		Animal animal = new Animal("Victor", "Dog", 160, 5.0);
		RescueCenter rescue = new RescueCenter("Victors Center", 100);

		System.out.println(animal.getName() + " " + animal.getSpecies() + " " + animal.getWeight() + " " + animal.getDailyFoodAmount());
		System.out.println(animal.calculateWeeklyFood());
		System.out.println(animal.determineWeightCategory());
		animal.displayAnimalAnalysis();
		
		System.out.println(rescue.getRescueName());
		System.out.println(rescue.getAnimalCount());
		rescue.addAnimal(animal);
		System.out.println(rescue.getAnimalCount());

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
	
	// Created all my getters.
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
	
	double calculateWeeklyFood()
	{
		return 7 * dailyFoodAmount;
	}
	
	String determineWeightCategory()
	{
		final int SMALL_WEIGHT = 20;
		final int MEDIUM_WEIGHT = 50;
		final int LARGE_WEIGHT = 100;
		
		if (weight < SMALL_WEIGHT)
		{
			return "Small";
		}
		else if (weight < MEDIUM_WEIGHT)
		{
			return "Medium";
		}
		else if (weight < LARGE_WEIGHT)
		{
		return "Large";
		}
		else
		{
			return "Extra Large";
		}
	}
	
	void displayAnimalAnalysis()
	{
		System.out.println(
				  "Name: " + name
				+ "\nSpecies: " + species 
				+ "\nWeight: " + weight 
				+ "\nWeight Category: " + determineWeightCategory()
				+ "\nDaily food amount: " + dailyFoodAmount
				+ "\nWeekly food amount: " + calculateWeeklyFood());
	}
	
	
}

class RescueCenter
{
	private String name;
	private Animal[] animals;
	private int animalCount;
	private int maxAnimals;
	

	RescueCenter(String name, int maxAnimals)
	{
		this.name = name;
		this.maxAnimals = maxAnimals;
		animals = new Animal[maxAnimals];
		animalCount = 0;
	}
	
	String getRescueName()
	{
		return name;
	}
	
	int getAnimalCount()
	{
		return animalCount;
	}
	
	void addAnimal(Animal newAnimal)
	{
		if(animalCount < maxAnimals)
		{
			animals[animalCount] = newAnimal;
			animalCount++;
		}
	}
}
	
	

