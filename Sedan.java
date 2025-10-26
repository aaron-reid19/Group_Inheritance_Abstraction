package problmedomain;

public class Sedan extends Vehicle{
	char TrunkSize;
	int Quantity;

	public Sedan(Long carID, String vehicleType, String subtype, int speed, double fuel, int seats, int year,
			String drivetrain, int price, int quantity, char trunkSize) {
		super(carID, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price);
		this.Quantity = quantity; 
		this.TrunkSize = trunkSize;
	}



	@Override
	public boolean isAvailable() {
		
		return Quantity > 0;
	}
	@Override
	public void checkout() {
		Quantity = Quantity-1;		
	}
	public char getTrunkSize() {
		return TrunkSize;
	}



	public void setTrunkSize(char trunkSize) {
		TrunkSize = trunkSize;
	}



	public int getQuantity() {
		return Quantity;
	}



	public void setQuantity(int quantity) {
		Quantity = quantity;
	}



	@Override
	public String toString() {
		
		return  ("\n---------------------------------\nCarID: " + getCarID() + "\nVehicleType: " + getVehicleType() + "\nSubtype: "
				+ getSubtype() + "\nSpeed: " + getSpeed() + "\nFuel: " + getFuel() + "\nNumber of Seats: "
				+ getSeats() + "\nYear: " + getYear() + "\nDriveTrain: " + getDrivetrain() 
				+ "\nPrice: " + getPrice() + "\nQuantity: " + Quantity +
				"\nTrunk Size: "+TrunkSize
				+ "\nAvailable: " + isAvailable());
				}
	

}

	
	

