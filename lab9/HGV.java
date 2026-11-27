// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				27/11/2026
// Purpose :			Store the cargo capacity and calculate the import duty.

public class HGV extends RoadVehicle
{
	private int cargo;

	public HGV()
	{
		this(0, 0, 0);
	}

	public HGV(int cargo, int wheels, int passengers)
	{
		super(wheels, passengers);
		this.cargo = cargo;
	}

	public int getCargo()
	{
		return cargo;
	}

	public void setCargo(int cargo)
	{
		this.cargo = cargo;
	}

	@Override
	public double calculateDuty()
	{
		return getVehicleValue() * HGVTAXRATE;
	}
}