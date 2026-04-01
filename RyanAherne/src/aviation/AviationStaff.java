package aviation;

public abstract class AviationStaff {
	// declare class variables
float id;
String name;
float hourlyRate;
float normalNumOfHours = 37.5f;
float salary;
static int airMiles = 50000;

//abstract calculate salary method
abstract void calculateSalary();

//abstract display method
abstract void display();

// static method for setting the air miles value
static void setAirMiles(int value) {
	airMiles = value;
	System.out.println("Air Miles set!");
}
	
}
