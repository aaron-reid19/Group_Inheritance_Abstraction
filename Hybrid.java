package problmedomain;

public class Hybrid extends Vehicle{
	int Quantity;
	String PowerTrain;
	int ElectricalRange;
	
	
	public Hybrid() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Hybrid(Long carID, String vehicleType, String subtype, int speed, double fuel, int seats, int year,
			String drivetrain, int price, int quantity, String powerTrain, int electricalRange) {
		super(carID, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price);
		this.Quantity = quantity;
		this.PowerTrain = powerTrain;
		this.ElectricalRange = electricalRange;
		
	}

	
	
	
	public int getQuantity() {
		return Quantity;
	}

	public void setQuantity(int quantity) {
		Quantity = quantity;
	}

	public String getPowerTrain() {
		return PowerTrain;
	}

	public void setPowerTrain(String powerTrain) {
		PowerTrain = powerTrain;
	}

	public int getElectricalRange() {
		return ElectricalRange;
	}

	public void setElectricalRange(int electricalRange) {
		ElectricalRange = electricalRange;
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
				+ "\nPrice: " + getPrice() + "\nQuantity: " + Quantity +"\nPower Train: " + PowerTrain +
				"\nElectrical Range: " + ElectricalRange+ "\nAvailable: " + isAvailable());
				}

}
