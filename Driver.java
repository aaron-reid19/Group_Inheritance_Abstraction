package problmedomain;

import java.nio.file.Path;
import java.nio.file.Paths;

public class Driver {

	public static void main(String[] args) {
		VehicleController v = new VehicleController();
		
		v.loadVehicleList();
		v.DisplayMenu();
		

	}

}
