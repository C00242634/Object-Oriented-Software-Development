// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				26/11/2026
// Purpose :			Store the car type and calculate the import duty.

public class Car extends RoadVehicle
{
	private String carType;

	public Car()
	{
		this("", 0, 0);
	}

	public Car(String carType, int wheels, int passengers)
	{
		super(wheels, passengers);
		this.carType = carType;
	}

	public String getType()
	{
		return carType;
	}

	public void setType(String carType)
	{
		this.carType = carType;
	}

	@Override
	public double calculateDuty()
	{
		return getVehicleValue() * CARTAXRATE;
	}
}