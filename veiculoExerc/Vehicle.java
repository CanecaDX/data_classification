public class Vehicle{
	private int passengers;
	private int fuelCap;
	private float mpg;
	
	public Vehicle(int passengers, int fuelCap, float mpg){
		this.passengers = passengers;
		this.fuelCap = fuelCap; 
		this.mpg = mpg;
	}
	
		public int getPassengers(){
			return passengers;
		}

		public int getFuelCap(){
			return fuelCap;
		}

		public float getMpg(){
			return mpg;
		}

		public void setPassengers(int n){
			this.passengers = n;
		}

		public void setFuelCap(int n){
			this.fuelCap = n;
		}

		public void setMpg(float n){
			this.mpg = n;
		}

}
