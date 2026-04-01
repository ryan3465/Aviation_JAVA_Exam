package aviation;

//import second package
import bmicalculator.BMICalculator;

//flight attendant class extends its superclass
public class FlightAttendant extends AviationStaff {
	// declare variables
	int numHolidays;
	String flightType;
	
	//constructor
	public FlightAttendant(float id, String name, float hourlyRate, int numHolidays, String flightType) {
		this.id = id;
		this.name = name;
		this.hourlyRate = hourlyRate;
		this.numHolidays = numHolidays;
		this.flightType = flightType;
				
	}
	
	// create a BMICalculator object for use in the Flight Attendant class - Flight attendant has a BMICalcualtor
	BMICalculator BMI = new BMICalculator(70f, 1.75f);
	
	//override the calculate salary method
	@Override
	void calculateSalary() {
		// if flight is trans atlantic double the hourly rate
		if(flightType.equals("Trans Atlantic")) {
			hourlyRate *= 2;
		}
		salary = hourlyRate * normalNumOfHours;
	}

	// override the display method and print out relevant details
	@Override
	void display() {
		System.out.println("ID: " + id + " Name: "+ name +  " Num Holidays: " + numHolidays + " Salary: " + salary);
	}
	
	// override the toString method and print relevant details off object
	@Override
	public String toString() {
		return "ID: " + id + " Name: "+ name +  " Num Holidays: " + numHolidays + " Salary: " + salary + " Flight Type: " + flightType + " Hourly Rate: " + hourlyRate + " Air Miles: " + airMiles;
	}
	
	public static void main(String[] args) {
		// statically set air miles
		FlightAttendant.setAirMiles(50000);
		
		// create new Flight attendant object
		FlightAttendant edmundHalley = new FlightAttendant(005f, "Edmund Halley", 50.00f, 30, "Trans Atlantic");
		// calculate edmund Halley salary
		edmundHalley.calculateSalary();
		// use to string method
		System.out.println(edmundHalley.toString());
		// calculate edmunds bmi and print category to screen, composition at work here
		edmundHalley.BMI.calculateBMI();
		edmundHalley.BMI.getBMIcategory();

	}

}
