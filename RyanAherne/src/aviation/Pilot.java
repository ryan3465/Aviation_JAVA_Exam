package aviation;

public abstract class Pilot extends AviationStaff {
	//declare variables
int numHolidays;

	// Pilot constructor
	public Pilot(float id, String name, float hourlyRate, float normalNumOfHours) {
		this.id = id;
		this.name = name;
		this.hourlyRate = hourlyRate;
		this.normalNumOfHours = normalNumOfHours;
	}
	
	// method for use in subclasses
	@Override
	void calculateSalary() {
	}
	
	// method for use in subclasses
	@Override
	void display() {
	}

	

}
