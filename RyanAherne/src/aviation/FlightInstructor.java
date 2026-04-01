package aviation;
//class extends superclass and also implements PilotAviationUnion
public class FlightInstructor extends Pilot implements PilotAviationUnion {
	//declare Variables
	float bonus;
	int numInstructionHours;
	float discountedUnionFee;
	
	//constructor
	public FlightInstructor(float id, String name, float hourlyRate, float normalNumOfHours, int numInstructionHours) {
		super(id, name, hourlyRate, normalNumOfHours);
		this.numInstructionHours = numInstructionHours;
	
	}
	
	
	@Override
	void calculateSalary() {
		salary = hourlyRate * normalNumOfHours;
	}
	
	@Override
	void display() {
		System.out.println("ID: " + id + " Name: "+ name +  " Bonus: " + bonus +  " Salary: " + salary);
	}
	
	//overloaded method for calculating the salary
	void calculateSalary(float bonus) {
		//if instruction hours are bigger than 20 set bonus to 300 and add to the salary
		if(numInstructionHours > 20) {
			bonus = 300f;
			this.bonus = bonus;
		    salary = (hourlyRate * normalNumOfHours) + bonus;
		}else
			salary = (hourlyRate * normalNumOfHours);
	}
	
	// overridden equals method - compares two objects and checks if values are the same
	@Override
	public boolean equals(Object obj) {
		FlightInstructor one = (FlightInstructor)obj;
		if(one.id==id && one.name == name && one.hourlyRate == hourlyRate && one.normalNumOfHours == normalNumOfHours && one.numInstructionHours == numInstructionHours)
		return true;
		else
			return false;
		
	}

	public static void main(String[] args) {
		FlightInstructor janeGoodall = new FlightInstructor(008f, "Jane Goodall", 100f,  37.5f, 30);
		janeGoodall.calculateSalary(0f);
		janeGoodall.display();
		
		//calculating the union fee
		janeGoodall.calculateUnionFee();
		
		//use of static methods in interface and class - methods called statically
		PilotAviationUnion.setAirMiles(10000);
		AviationStaff.setAirMiles(50000);
		
		//objects for use with the equals method - same values
		FlightInstructor myHusband = new FlightInstructor(003f, "Husband", 100f,  37.5f, 30);
		FlightInstructor myWife = new FlightInstructor(003f, "Husband", 100f,  37.5f, 30);
		
		// equals method
		System.out.println(myHusband.equals(myWife));

	}

	// overridden abstract union fee method from the interface
	@Override
	public void calculateUnionFee() {
		// discounted fee is equal to the discount factor multiplied by the union fee
		discountedUnionFee = DISCOUNT_FACTOR * UNION_FEE;
		System.out.println("Discounted fee: " + discountedUnionFee);
		
	}

}
