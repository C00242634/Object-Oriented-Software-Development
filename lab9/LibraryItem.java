// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				26/11/2026
// Purpose :			Store the type and ID of a library item.

public class LibraryItem
{
	private final String type;
	private final String ID;

	public LibraryItem(String type, String ID)
	{
		this.type = type;
		this.ID = ID;
	}

	@Override
	public String toString()
	{
		return type + " " + ID;
	}
}