package bmicalculator;

public class BMICalculator {
	//declare variables
	float weightKG;
	float heightM;
	float BMIValue;
	
	//constructor
	public BMICalculator(float weightKG, float heightM) {
		this.weightKG = weightKG;
		this.heightM = heightM;
	}
	
	// calculate BMI
	public void calculateBMI() {
		BMIValue = weightKG / (heightM * heightM);
		System.out.println("BMI Calculated");
	}
	
	//find category based on the value of the objects BMI
	public void getBMIcategory() {
		if(BMIValue < 18.5)
		System.out.println("UnderWeight"); 
		else if (BMIValue < 24.9)
			System.out.println("Normal Weight");
		else if (BMIValue < 29.9)
			System.out.println("Overweight");
		else 
			System.out.println("Obese");
	}
	

}
