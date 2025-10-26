package problmedomain;

public class PickupTruck extends Vehicle{
	int Quantity;
	String CargoBed;
	int CargoCapacity;
	
	public PickupTruck() {
		super();
		
	}

	public PickupTruck(Long carID, String vehicleType, String subtype, int speed, double fuel, int seats, int year,
			String drivetrain, int price, int quantity,String cargoBed, int cargoCapacity) {
		super(carID, vehicleType, subtype, speed, fuel, seats, year, drivetrain, price);
		this.Quantity = quantity;
		this.CargoBed = cargoBed;
		this.CargoCapacity = cargoCapacity;
	}

	
	
	public int getQuantity() {
		return Quantity;
	}

	public void setQuantity(int quantity) {
		Quantity = quantity;
	}

	public String getCargoBed() {
		return CargoBed;
	}

	public void setCargoBed(String cargoBed) {
		CargoBed = cargoBed;
	}

	public int getCargoCapacity() {
		return CargoCapacity;
	}

	public void setCargoCapacity(int cargoCapacity) {
		CargoCapacity = cargoCapacity;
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
				+ "\nPrice: " + getPrice() +"\nQuantity: " + Quantity + "\nCargo Beds: " + CargoBed
				+ "\nCargo Capacity: " + CargoCapacity
				+ "\nAvailable: " + isAvailable());
				}

}
