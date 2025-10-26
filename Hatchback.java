package problmedomain;

public class Hatchback extends Vehicle{
	int Quantity;
	char HatchType; 
	
	public Hatchback(Long carID, String vehicleType, String subtype, int speed, double fuel, int seats, int year,
			String drivetrain, int price, int quantity, char hatchType) {
		super(carID, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price);
		this.Quantity = quantity;
		this.HatchType = hatchType;
	}


	public int getQuantity() {
		return Quantity;
	}


	public void setQuantity(int quantity) {
		Quantity = quantity;
	}


	public char getHatchType() {
		return HatchType;
	}


	public void setHatchType(char hatchType) {
		HatchType = hatchType;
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
				+ getSeats() + "\nYear: " + getYear() + "\nDriveTrain: " + getDrivetrain() + "\nPrice: " + getPrice()
				+ "\nQuantity: " + Quantity + "\nHatch Type: " +HatchType + "\nAvailable: " + isAvailable());
				}

}
