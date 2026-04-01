package aviation;

public interface PilotAviationUnion {
	//Declare interface properties/variables and initialize
int UNION_FEE = 500;
float DISCOUNT_FACTOR = 0.5f;
static int airMiles = 10000;

//abstract method for calculating the union fee
void calculateUnionFee();

//static method for displaying airMiles
static void setAirMiles(int airMile) {
	System.out.println("Air Miles: " + airMile);
}
}
