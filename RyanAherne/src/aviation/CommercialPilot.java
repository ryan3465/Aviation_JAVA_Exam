package aviation;

public class CommercialPilot extends Pilot {
	//declare variables
	int numOfFlightHours;
	
	// constructor using super to call superclass's constructor
	public CommercialPilot(float id, String name, float hourlyRate, float normalNumOfHours) {
		super(id, name, hourlyRate, normalNumOfHours);
	}
	
	// overloaded constructor 
	public CommercialPilot(float id, String name, float hourlyRate, float normalNumOfHours, int numOfFlightHours, int numHolidays) {
		super(id, name, hourlyRate, normalNumOfHours);
		this.numOfFlightHours = numOfFlightHours;
		this.numHolidays = numHolidays;
	
	}
	
	//overridden calculate salary method
	@Override
	void calculateSalary() {
		//if flight hours are bigger than 10,000 than double hourly rate
		if (numOfFlightHours > 10000)
			hourlyRate*=2;
		
		salary = hourlyRate * normalNumOfHours;
		

	}
	
	//overridden display method that prints commercial pilots details
	@Override
	void display() {
		System.out.println("ID: " + id + " Name: "+ name +  " Num Holidays: " + numHolidays + " Num Flight Hours: " + numOfFlightHours + " Salary: " + salary);

	}
	
	//main
	public static void main(String[] args) {
		//create new commercial pilot object
		CommercialPilot carlFlannery = new CommercialPilot(006f, "Carl Flannery", 150.00f, 37.5f, 15000, 30);
		//calculate the salary
		carlFlannery.calculateSalary();
		//display info
		carlFlannery.display();
		
		//polymorphism at work here
		Pilot mariaMitchell = new CommercialPilot(009f, "Maria Mitchell", 150.00f, 37.5f, 15000, 30);
		//display
		mariaMitchell.display();

	}

}
