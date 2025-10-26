package problmedomain;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;




public class VehicleController {
	
	static final Path FILE_PATH = Paths.get("src/Res/vehicles (1).txt");
	Scanner in = new Scanner(System.in);
	List<Vehicle> vehicles = new ArrayList<>();
	
	
	// load vehicles
	public void loadVehicleList() {
		if(!Files.exists(FILE_PATH)) {
			System.out.println("No file found.");
			return;
			
		}
					
		
		try {
			List<String> lines = Files.readAllLines(FILE_PATH);
			for (String line: lines) {
				
				 
				String [] fields = line.split(";");
				
				Long carId = Long.parseLong(fields[0]);
				String vehicleType = fields[1];
				String subType = fields[2];
				int speed = Integer.parseInt(fields[3]);
				double fuel = Double.parseDouble(fields[4]);
				int seats = Integer.parseInt(fields[5]);
				int year = Integer.parseInt(fields[6]);
				String driveTrain = fields[7];
				int price = Integer.parseInt(fields[8]);
				
				
				long firstDigit = fields[0].charAt(0);
				Vehicle v = null;
				
				if (firstDigit == '1') {
					int quantity = Integer.parseInt(fields[9]);
					char trunkSize = fields[10].charAt(0);
					v = new Sedan(carId,vehicleType,subType, speed,fuel, seats,year,driveTrain,price, quantity, trunkSize);
					
				}
				
				else if (firstDigit == '2') {
					int quantity = Integer.parseInt(fields[9]);
					char hatchType = fields[10].charAt(0);
					v = new Hatchback(carId,vehicleType,subType, speed,fuel, seats,year,driveTrain,price, quantity, hatchType);
				}
				
				else if (firstDigit == '3') {
					int quantity = Integer.parseInt(fields[9]);
					v = new SUV(carId,vehicleType,subType, speed,fuel, seats,year,driveTrain,price, quantity);
				}
				
				else if (firstDigit == '4' || firstDigit =='5') {
					int quantity = Integer.parseInt(fields[9]);
					String powerTrain = fields[10];
					int electricalRange = Integer.parseInt(fields[11]);
					v = new Hybrid(carId,vehicleType,subType, speed,fuel, seats,year,driveTrain,price, quantity, powerTrain, electricalRange);

				}
				
				else if (firstDigit == '6') {
					int quantity = Integer.parseInt(fields[9]);
					String cargoBed = fields[10];
					int cargoCapacity = Integer.parseInt(fields[11]);
					v = new PickupTruck(carId,vehicleType,subType, speed,fuel, seats,year,driveTrain,price, quantity,cargoBed, cargoCapacity );
				}
				
			if(v!=null) {
				vehicles.add(v);
			}
				}
			
			
		
		}catch(IOException e) {
			 System.out.println(e);
		}
		}
	
	
	
	// Display menu
	public void DisplayMenu() {
		boolean running = true; 
		while (running) {
			
		
		System.out.println("Welcome to DriveMasters\nPlease choose any option below\n---------------------------------\n"
				+ "1        Purchase Vehicle\n"
				+ "2        Display Vehicle by Type\n"
				+ "3        Display Vehicles by Subtype\n"
				+ "4		Produce a Random List of Vehicles\n"
				+ "5		Save & Exit");
		System.out.println("Enter option: ");
		int option = in.nextInt();
		if(option == 1) {
			Purchase();
		}
		else if (option == 2) {
			VehicleTypeisplay();
		}
		else if (option == 3) {
			VehicleSubTypeisplay();
		}
		else if(option == 4) {
			generateRandomList();
		}
		else if (option == 5) {
			SaveVehicleList();
			
			System.out.println("Saving Vehicles... Done!\n\nGoodBye!");
			running = false;
		}
		}
	}
		
	// customer purchase
	public void Purchase() {
	    System.out.println("Enter CarID: ");
	    Long purchaseSearch = in.nextLong();
	    
	    Vehicle found = null;
	    for(Vehicle v: vehicles) {
	        if (v.getCarID().equals(purchaseSearch)) {
	            found = v;
	            break;  
	        }
	    }

	    if (found == null) {
	        System.out.println("Vehicle not found!");
	    }
	    else if (!found.isAvailable()) {
	        System.out.println("Vehicle not available!");
	    }
	    else {
	        found.checkout();
	        System.out.println("The vehicle \"" + found.getVehicleType() + " " + found.getSubtype() + "\" has been checked out.");
	    }
	}

	public void VehicleTypeisplay() {
		System.out.println("Enter vehicle type to search for: (Sedan, SUV, Hatchback, Pickup Truck and Hybrid car)");
		in.nextLine();
		String vehicleInput = in.nextLine();
		System.out.println("Matching Vehicles:");
				
		for(Vehicle v: vehicles) {
           if (v.getVehicleType().equalsIgnoreCase(vehicleInput) ) {
        	   System.out.println(v);
           }
        }
	}
	
	public void VehicleSubTypeisplay() {
		System.out.println("#	Sub Type\n"
				+ "1	Sedan\n"
				+ "2	HatchBack\n"
				+ "3	SUV\n"
				+ "4	Hybrid\n"
				+ "5	Pickup Truck\n"
				+ "");
		int vehicleTypeinput = in.nextInt();
		in.nextLine();
		if (vehicleTypeinput == 1) {
			System.out.println("Enter a format (L for Large/Spacious trunk, S for Small Trunk, or M for Moderate Trunk):");
			char vehicleFormat = in.next().charAt(0);
			for(Vehicle v: vehicles) {
				if (v instanceof Sedan && vehicleFormat == ((Sedan) v).getTrunkSize() ) {
					System.out.println("Matching Vehicles");
					System.out.println(v);
					
				}
			}
		
		}
		else if (vehicleTypeinput == 2) {
			System.out.println("Enter HatchType (S for Standard Liftgate, T for Split Liftgate, P for Power Liftgate:");
			char vehicleFormat = in.next().charAt(0);
			for(Vehicle v: vehicles) {
				if (v instanceof Hatchback && vehicleFormat == ((Hatchback) v).getHatchType()) {
					System.out.println("Matching Vehicles");
					System.out.println(v);
				}
			}
		}
		else if (vehicleTypeinput == 3) {
			System.out.println("Enter Drivetrain (AWD for All Wheel Drive, 4WD for Four Wheel Drive):");
			String vehicleFormat = in.nextLine();
			for(Vehicle v: vehicles) {
				if (v instanceof SUV && vehicleFormat.equalsIgnoreCase(((SUV) v).getDrivetrain())  ) {
					System.out.println("Matching Vehicles");
					System.out.println(v);
				}
			}
		}
		else if (vehicleTypeinput == 4) {
			System.out.println("Enter a PowerTrain (E for Series Hybrid, A for Parallel Hybrid, PHEV for Plug-in Hybrid:");
			String vehicleFormat = in.nextLine();
			for(Vehicle v: vehicles) {
				if (v instanceof Hybrid && vehicleFormat.equalsIgnoreCase(((Hybrid) v).getPowerTrain())) {
					System.out.println("Matching Vehicles");
					System.out.println(v);
				}
			}
		}
		else if (vehicleTypeinput == 5) {
			System.out.println("Enter CargoBeds (SB for Short Beds, EB for Extended Beds, DB for Dump Beds):");
			String vehicleFormat = in.nextLine();
			for(Vehicle v: vehicles) {
				if (v instanceof PickupTruck && vehicleFormat.equalsIgnoreCase( ((PickupTruck) v).getCargoBed() ) ) {
					System.out.println("Matching Vehicles");
					System.out.println(v);
				}
			}
		}	
	}
			
	// produce a list of random vehicles
	public void generateRandomList() {
		System.out.println("Enter number of vehicles:");
		int vehiclenum = in.nextInt(); 
		
		if (vehiclenum > vehicles.size()) {
			vehiclenum = vehicles.size();
		}
		List<Vehicle> randomVehicles = new ArrayList<>(vehicles);
		Collections.shuffle(randomVehicles);
		randomVehicles.stream().limit(vehiclenum).forEach(System.out:: println);
	}
	
	// save and exit
	public void SaveVehicleList() {
		try {
			List<String> linesToWrite = new ArrayList<>();
			
			for(Vehicle v : vehicles) {
				Long writecarId = v.getCarID();
				String writeVehicleType = v.getVehicleType();
				String writeSubType = v.getSubtype();
				int writeSpeed = v.getSpeed();
				double writeFuel = v.getFuel();
				int writeSeats = v.getSeats();
				int writeYear = v.getYear();
				String writeDriveTrain = v.getDrivetrain();
				int writePrice = v.getPrice();
				
				
				if (v instanceof Sedan) {
					int writeQuantity = ((Sedan) v).getQuantity();
					int writeTrunkSize = ((Sedan) v).getTrunkSize();
					String vehicleLine = writecarId +";" + writeVehicleType + ";" + writeSubType + ";" + writeSpeed + ";" + writeFuel + ";" +
							writeSeats + ";" + writeYear + ";" + writeDriveTrain + ";" +writePrice + ";" + writeQuantity + ";"
							+ writeTrunkSize;
					linesToWrite.add(vehicleLine);
				}
				if (v instanceof Hatchback) {
					int writeQuantity = ((Hatchback) v).getQuantity();
					char writeHatchType = ((Hatchback) v).getHatchType();
					String vehicleLine = writecarId +";" +writeVehicleType + ";" + writeSubType + ";" + writeSpeed + ";" + writeFuel + ";" +
							writeSeats + ";" + writeYear + ";" + writeDriveTrain + ";" + writePrice+ ";"+  writeQuantity + ";" + writeHatchType;
					linesToWrite.add(vehicleLine);
				}
				if (v instanceof SUV) {
					int writeQuantity = ((SUV) v).getQuantity();
					String vehicleLine = writecarId +";" + writeVehicleType + ";" + writeSubType + ";" + writeSpeed + ";" + writeFuel + ";" +
							writeSeats + ";" + writeYear + ";" + writeDriveTrain + ";" + writePrice + ";" + writeQuantity;
					linesToWrite.add(vehicleLine);
				}
				if (v instanceof Hybrid) {
					int writeQuantity = ((Hybrid) v).getQuantity();
					String writePower = ((Hybrid) v).getPowerTrain();
					int writeElect = ((Hybrid) v).getElectricalRange();
					String vehicleLine =  writecarId +";" + writeVehicleType + ";" + writeSubType + ";" + writeSpeed + ";" + writeFuel + ";" +
							writeSeats + ";" + writeYear + ";" + writeDriveTrain + ";"+ writePrice + ";" + writeQuantity + ";" + writePower + ";"
							+ writeElect;
					linesToWrite.add(vehicleLine);
				}
				if (v instanceof PickupTruck) {
					int writeQuantity = ((PickupTruck) v).getQuantity();
					String WriteBed = ((PickupTruck) v).getCargoBed();
					int writeCargoCap = ((PickupTruck) v).getCargoCapacity();
					String vehicleLine = writecarId +";" + writeVehicleType + ";" + writeSubType + ";" + writeSpeed + ";" + writeFuel + ";" +
							writeSeats + ";" + writeYear + ";" + writeDriveTrain + ";"+ writePrice + ";" + writeQuantity + ";" +WriteBed
							+ ";" +writeCargoCap;
					linesToWrite.add(vehicleLine);
				}
				Files.write(FILE_PATH, linesToWrite);
			}
		}
			
		catch (IOException e) {
			System.out.println(e);
		}
		
			
			
		}

}
