
public class AnimalTesting {

	public static void main(String[] args) {
		// Animal class objects.
		Animal animal1 = new Animal("Victor", "Dog", 160, 5.0);
		Animal animal2 = new Animal("Deb", "Tiger", 180, 10.0);
		Animal animal3 =  new Animal("John", "Cat", 40, 2.0);
		
		// RescueCenter Object
		RescueCenter rescue = new RescueCenter("Victors Center", 100);

		// Testing the Animal class.
		System.out.println("\nTesting Animal Getters");
		System.out.println(animal1.getName() + " " + animal1.getSpecies() + " " + animal1.getWeight() + " " + animal1.getDailyFoodAmount());
		
		System.out.println("\nTesting Weekly food");
		System.out.println(animal1.calculateWeeklyFood());
		
		System.out.println("\nTesting Weight Category");
		System.out.println(animal1.determineWeightCategory());
		
		System.out.println("\nTesting Animal Analysis");
		animal1.displayAnimalAnalysis();
		
		// Testing the RescueCenter class.
		System.out.println("\nTesting RescueCenter Getters");
		System.out.println(rescue.getRescueName());
		System.out.println(rescue.getAnimalCount());
	
		System.out.println("Testing addAnimal");
		rescue.addAnimal(animal1);
		rescue.addAnimal(animal2);
		rescue.addAnimal(animal3);
		
		System.out.println(rescue.getAnimalCount());
		
		System.out.println("Testing displayAnimalResults");
		rescue.displayAnimalResults();
		
		System.out.println("\nTesting Total Weekly Food");
		System.out.println(rescue.calculateTotalWeeklyFood());
		
		System.out.println("\nTesting Empty Rescue Center");
		RescueCenter empty = new RescueCenter("Empty", 1000);
		System.out.println(empty.calculateTotalWeeklyFood());
		
		System.out.println("\nTesting Average Daily Food");
		System.out.printf("%.2f%n", rescue.calculateAverageDailyFood());
		
		System.out.println("\nTesting Empty Rescue Average Daily Food");
		System.out.printf("%.2f%n", empty.calculateAverageDailyFood());
		
		System.out.println("\nTesting Animals At or Above Average Daily Food");
		rescue.displayAnimalsAtOrAboveAverageDailyFood(rescue.calculateAverageDailyFood());
		
		System.out.println("\nTesting Empty Rescue Center");
		empty.displayAnimalsAtOrAboveAverageDailyFood(empty.calculateAverageDailyFood());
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
				  "\nName: " + name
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
	
	void displayAnimalResults()
	{
		System.out.println("\n========== Animal " + name + " Summary ==========");
		System.out.println("\nRescue Name: " + name);
	    System.out.println("Maximum number of animals: " + maxAnimals);
	    System.out.println("Current number of animals: " + animalCount);

		for(int i = 0; i < animalCount; i++)
		{
			animals[i].displayAnimalAnalysis();
		}
	}
	
	double calculateTotalWeeklyFood()
	{
		double totalWeeklyFood = 0;
		
		for(int i = 0; i < animalCount; i++)
		{
			totalWeeklyFood += animals[i].calculateWeeklyFood();
		}
		
		return totalWeeklyFood;
	}
	
	double calculateAverageDailyFood()
	{
		double totalDailyFood = 0;
		double averageDailyFood = 0;
		
		for(int i = 0; i < animalCount; i++)
		{
			totalDailyFood += animals[i].getDailyFoodAmount();
		}
		
		if(animalCount > 0)
		{
			averageDailyFood = totalDailyFood / animalCount;
		}
		
		return averageDailyFood;
	}
	
	void displayAnimalsAtOrAboveAverageDailyFood(double average)
	{
		for(int i = 0; i < animalCount; i++)
		{
			if(animals[i].getDailyFoodAmount() >= average) 
			{
				
				System.out.printf("%s: %.2f cups%n", animals[i].getName(), animals[i].getDailyFoodAmount());
			}
			
		}
	}
}


	
	

