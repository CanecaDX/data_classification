public class Truck extends Vehicle{
	private int cargoCap;
	
	public Truck(int passengers, int fuelCap, float mpg, int cargoCap){
		super(passengers, fuelCap, mpg);
		this.cargoCap = cargoCap;
	}	
	
	public int getCargoCap(){
		return cargoCap;
	}
	
	public void setCargoCap(int n){
		this.cargoCap = n;
	}

}
