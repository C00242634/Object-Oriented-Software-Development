// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				26/11/2026
// Purpose :			Store the wheels, passengers and value of a road vehicle.

public abstract class RoadVehicle implements ImportDuty
{
	private int wheels;
	private int passengers;
	private double vehicleValue;

	public RoadVehicle()
	{
		this(0, 0);
	}

	public RoadVehicle(int wheels, int passengers)
	{
		this.wheels = wheels;
		this.passengers = passengers;
	}

	public int getWheels()
	{
		return wheels;
	}

	public void setWheels(int wheels)
	{
		this.wheels = wheels;
	}

	public int getPass()
	{
		return passengers;
	}

	public void setPass(int passengers)
	{
		this.passengers = passengers;
	}

	public double getVehicleValue()
	{
		return vehicleValue;
	}

	public void setVehicleValue(double vehicleValue)
	{
		this.vehicleValue = vehicleValue;
	}

	@Override
	public abstract double calculateDuty();
}