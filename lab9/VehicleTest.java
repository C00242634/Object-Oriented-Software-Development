// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				26/11/2026
// Purpose :			Display the import duty on a car and an HGV.

public class VehicleTest
{
	public static void main(String[] args)
	{
		Car car;
		HGV hgv;

		car = new Car("saloon", 4, 5);
		hgv = new HGV(18000, 6, 2);
		car.setVehicleValue(20000);
		hgv.setVehicleValue(20000);

		System.out.printf("Car duty: EUR %.2f%n", car.calculateDuty());
		System.out.printf("HGV duty: EUR %.2f%n", hgv.calculateDuty());
	}
}