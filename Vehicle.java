package problmedomain;

public abstract class Vehicle {
	private Long CarID;
	private String VehicleType;
	private String Subtype;
	private int Speed;
	private double Fuel;
	private int Seats;
	private int Year;
	private String Drivetrain;
	private int Price;

	public Vehicle(Long carID, String vehicleType, String subtype, int speed, double fuel, int seats, int year,
			String drivetrain, int price) {

		this.CarID = carID;
		this.VehicleType = vehicleType;
		this.Subtype = subtype;
		this.Speed = speed;
		this.Fuel = fuel;
		this.Seats = seats;
		this.Year = year;
		this.Drivetrain = drivetrain;
		this.Price = price;
	}

	public Vehicle() {
		super();
		
	}

	public Long getCarID() {
		return CarID;
	}

	public void setCarID(Long carID) {
		CarID = carID;
	}

	public String getVehicleType() {
		return VehicleType;
	}

	public void setVehicleType(String vehicleType) {
		VehicleType = vehicleType;
	}

	public String getSubtype() {
		return Subtype;
	}

	public void setSubtype(String subtype) {
		Subtype = subtype;
	}

	public int getSpeed() {
		return Speed;
	}

	public void setSpeed(int speed) {
		Speed = speed;
	}

	public double getFuel() {
		return Fuel;
	}

	public void setFuel(double fuel) {
		Fuel = fuel;
	}

	public int getSeats() {
		return Seats;
	}

	public void setSeats(int seats) {
		Seats = seats;
	}

	public int getYear() {
		return Year;
	}

	public void setYear(int year) {
		Year = year;
	}

	public String getDrivetrain() {
		return Drivetrain;
	}

	public void setDrivetrain(String drivetrain) {
		Drivetrain = drivetrain;
	}

	public int getPrice() {
		return Price;
	}

	public void setPrice(int price) {
		Price = price;
	}

	public abstract boolean isAvailable();

	public abstract void checkout();

	@Override
	public String toString() {
		
		return  ("CarID: " + getCarID() + "\nVehicleType: " + getVehicleType() + "\nSubtype: "
				+ getSubtype() + "\nSpeed: " + getSpeed() + "\nFuel: " + getFuel() + "\nNumber of Seats: "
				+ getSeats() + "\nYear: " + getYear() + "\nDriveTrain: " + getDrivetrain() + "\nPrice: " + getPrice()
				+ "\nAvailable: " + isAvailable());
				}

}
