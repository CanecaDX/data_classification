public class OffRoad extends Vehicle{
	private int groundClearance;
	
	public OffRoad(int passengers, int fuelCap, float mpg, int groundClearance){
		super(passengers, fuelCap, mpg);
		this.groundClearance = groundClearance;
	}	
	
	public int getGroundClearance(){
		return groundClearance;
	}
	
	public void setGroundClearance(int n){
		this.groundClearance = n;
	}

}
