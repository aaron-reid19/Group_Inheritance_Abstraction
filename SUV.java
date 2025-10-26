package problmedomain;

public class SUV extends Vehicle{
	int Quantity;
		

	public SUV() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SUV(Long carID, String vehicleType, String subtype, int speed, double fuel, int seats, int year,
			String drivetrain, int price, int quantity) {
		super(carID, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price);
		this.Quantity = quantity;
	}

	
	
	public int getQuantity() {
		return Quantity;
	}

	public void setQuantity(int quantity) {
		Quantity = quantity;
	}

	@Override
	public boolean isAvailable() {
		
		return Quantity > 0;
	}
	@Override
	public void checkout() {
		Quantity = Quantity-1;		
	}
	
	@Override
	public String toString() {
		
		return  ("\n---------------------------------\nCarID: " + getCarID() + "\nVehicleType: " + getVehicleType() + "\nSubtype: "
				+ getSubtype() + "\nSpeed: " + getSpeed() + "\nFuel: " + getFuel() + "\nNumber of Seats: "
				+ getSeats() + "\nYear: " + getYear() + "\nDriveTrain: " + getDrivetrain() 
				+ "\nPrice: " + getPrice() + "\nQuantity: " + Quantity 
				+ "\nAvailable: " + isAvailable());
				}
}
