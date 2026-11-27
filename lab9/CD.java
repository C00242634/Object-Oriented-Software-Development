// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				26/11/2026
// Purpose :			Work out the loan price of a CD by its number of tracks.

public class CD extends LibraryItem implements LoanItem
{
	private String band;
	private String title;
	private int numTracks;

	public CD(String ID, String band, String title, int numTracks)
	{
		super("CD", ID);
		this.band = band;
		this.title = title;
		this.numTracks = numTracks;
	}

	@Override
	public double calculatePrice()
	{
		return numTracks * 0.20; // Twenty cents per track.
	}

	@Override
	public String toString()
	{
		return super.toString() + " - " + title + " by " + band;
	}
}