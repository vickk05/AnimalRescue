import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: Victor Munoz
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class Project02AnimalRescue
{
	public static void main(String[] args)
	{
		displayProgramSummary();

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= SETUP =================
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{
			// Add code to read the values from the file
			// Implement using lecture and Dealership Example
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			Animal animal = new Animal(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		}

		fileScanner.close();
	}

	// ================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}

	// ================= DISPLAY =================
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
}

//================= ANIMAL CLASS =================
//After independently implementing and testing the Animal class,
//add your completed Animal class below.

/**
 *  The animal class will store information about an animal.
 */

class Animal
{
	// Creating private animal instance variables
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	
	
	/**
	 * Creates an animal
	 * @param name the animal's name
	 * @param species the animals species
	 * @param weight the animal's weight
	 * @param dailyFoodAmount daily food in cups
	 */
	Animal (String name, String species, double weight, double dailyFoodAmount)
	{
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
				
	}
	// These are the getter methods I created that will retrieve the animals' information.

	/**
	 * Gets the name of the animal.
	 * @return the animal's name
	 */
	String getName()
	{
		return name;
	}
	
	/**
	 * Gets the species of the animal.
	 * @return the animal's species
	 */
	String getSpecies()
	{
		return species;
	}
	
	/**
	 * Gets the animals' weights.
	 * @return the animal's weight
	 */
	double getWeight()
	{
		return weight;
	}
	
	/**
	 * Gets the animals' daily food amount.
	 * @return the animals' daily food amount
	 */
	double getDailyFoodAmount()
	{
		return dailyFoodAmount;
	}
	
	/**
	 * Calculates the daily food by 7 to receive the weekly food of a animal.
	 * @return the weekly food
	 */
	double calculateWeeklyFood()
	{
		final int DAYS_WEEK = 7;
		return DAYS_WEEK * dailyFoodAmount;
	}
	
	/**
	 * Use an if-else multiway statement to get the weight category based on weight.
	 * @return the weight category
	 */
	String determineWeightCategory()
	{
		final int SMALL_WEIGHT = 20;
		final int MEDIUM_WEIGHT = 50;
		final int LARGE_WEIGHT = 100;
		
		String weightCategory;
		
		if (weight < SMALL_WEIGHT)
		{
			weightCategory = "Small";
		}
		else if (weight < MEDIUM_WEIGHT)
		{
			weightCategory = "Medium";
		}
		else if (weight < LARGE_WEIGHT)
		{
			weightCategory = "Large";
		}
		else
		{
			weightCategory = "Extra Large";
		}
		
		return weightCategory;
	}
	
	/**
	 * Displays the animals' information.
	 */
	void displayAnimalAnalysis()
	{
		System.out.println(
				  "Name: " + name
				+ "\nSpecies: " + species 
				+ "\nWeight: " + weight + " lbs" 
				+ "\nWeight Category: " + determineWeightCategory());
		
		System.out.printf("Daily food amount: %.2f cups%n", dailyFoodAmount);
		
		System.out.printf("Weekly food amount: %.2f cups%n", calculateWeeklyFood());
			
	    System.out.println("----------------------------------------");

	    
	}
}

//================= RESCUE CENTER CLASS =================
//After independently implementing and testing each RescueCenter
//method, add your completed RescueCenter class below.

/**
 * Stores and deals with all the animals in the rescue center.
 */
class RescueCenter
{
	private String name;
	private Animal[] animals;
	private int animalCount;
	private int maxAnimals;
	

	/**
	 * Creates a rescue center with a max number of animals.
	 * @param name the name of the rescue center
	 * @param maxAnimals the max number of animals allowed
	 */
	RescueCenter(String name, int maxAnimals)
	{
		this.name = name;
		this.maxAnimals = maxAnimals;
		animals = new Animal[maxAnimals];
		animalCount = 0;
	}
	
	/**
	 * 
	 * @return the rescue centers name
	 */
	String getRescueName()
	{
		return name;
	}
	
	/**
	 * 
	 * @return current number of animals
	 */
	int getAnimalCount()
	{
		return animalCount;
	}
	
	/**
	 * Adds an animal as long as the rescue center has space, 
	 * If not, it'll show it can't be added.
	 * @param newAnimal the animal being added.
	 */
	void addAnimal(Animal newAnimal)
	{
		// The if-else statement checks if there is room for another animal.
		if (animalCount < maxAnimals)
		{
			animals[animalCount] = newAnimal;
			animalCount++;
		}
		else
		{
			System.out.println(name + " is full. Can't add " + newAnimal.getName());
		}
	}
	
	/**
	 * Displays the center's information and the animals.
	 */
	void displayAnimalResults()
	{
		System.out.println("\n========== Animal " + name + " Summary ==========");
		System.out.println("\nRescue Name: " + name);
	    System.out.println("Maximum number of animals: " + maxAnimals);
	    System.out.println("Current number of animals: " + animalCount);
	    System.out.println();
	    
	    // This for loop will display each animal's information.
		for (int i = 0; i < animalCount; i++)
		{
			animals[i].displayAnimalAnalysis();
		}
	}
	
	/**
	 * Calculates the total weekly food needed.
	 * @return the total weekly food
	 */
	double calculateTotalWeeklyFood()
	{
		double totalWeeklyFood = 0;
		
		// We use a for loop that will repeat until all animals' food has been added up.
		for (int i = 0; i < animalCount; i++)
		{
			totalWeeklyFood += animals[i].calculateWeeklyFood();
		}
		
		return totalWeeklyFood;
	}
	
	/**
	 * Calculates the average daily food for all animals.
	 * @return the average daily food
	 */
	double calculateAverageDailyFood()
	{
		double totalDailyFood = 0;
		double averageDailyFood = 0;
		
		// The for loop adds up all the animals' daily food amount.
		for (int i = 0; i < animalCount; i++)
		{
			totalDailyFood += animals[i].getDailyFoodAmount();
		}
		
		// The if statement will prevent division by zero.
		if (animalCount > 0)
		{
			averageDailyFood = totalDailyFood / animalCount;
		}
		
		return averageDailyFood;
	}
	
	/**
	 * Displays all animals above or at average daily food amount
	 * @param average food amount
	 */
	void displayAnimalsAtOrAboveAverageDailyFood(double average)
	{
		System.out.println("Animals at or above the average daily food amount:");
		
		/*
		 *  The for loop will run through the animals and check if the animal is at or 
		 *  above average.
		 */
		for (int i = 0; i < animalCount; i++)
		{
			if (animals[i].getDailyFoodAmount() >= average) 
			{
				
				System.out.printf("%s: %.2f cups%n", animals[i].getName(), animals[i].getDailyFoodAmount());
			}
			
		}
	}
	
	/**
	 * Writes the rescue center's animal information and food analysis
	 * to a text file and displays the file's absolute path.
	 * @param fileName the name of the output file
	 * @throws FileNotFoundException if the file can't be opened
	 */
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException 
	{
		File file = new File(fileName);
		PrintWriter output = new PrintWriter(file);

		
		output.println("========== Animal " + name + " Summary ==========");
		
		output.println(
				  "\nRescue Name: " + name
				+ "\nMaximum number of animals: " + maxAnimals
				+ "\nCurrent number of animals: " + animalCount);
		
		output.println();
		
		for (int i = 0; i < animalCount; i++)
		{
			output.println(
					"Name: " + animals[i].getName()
					+ "\nSpecies: " + animals[i].getSpecies()
					+ "\nWeight: " + animals[i].getWeight() + " lbs"
					+ "\nWeight Category: " + animals[i].determineWeightCategory());
			
			output.printf("Daily food amount: %.2f cups%n",
	                animals[i].getDailyFoodAmount());

	        output.printf("Weekly food amount: %.2f cups%n",
	                animals[i].calculateWeeklyFood());

	        output.println("----------------------------------------");
		}
		
		output.println("\n========== " + name + " Food Analysis ==========");

		output.println("Total number of animals: " + animalCount);

		output.printf("Total weekly food required: %.2f cups%n",
		        calculateTotalWeeklyFood());

		double average = calculateAverageDailyFood();

		output.printf("Average daily food amount: %.2f cups%n", average);

		output.println("Animals at or above the average daily food amount:");

		for (int i = 0; i < animalCount; i++)
		{
		    if (animals[i].getDailyFoodAmount() >= average)
		    {
		        output.printf("%s: %.2f cups%n",
		                animals[i].getName(),
		                animals[i].getDailyFoodAmount());
		    }
		}

		output.println("========================================");

		output.close();

		System.out.println("\nResults written to file: " + file.getAbsolutePath());
	}
	
	
}
