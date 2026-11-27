// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				26/11/2026
// Purpose :			Work out the loan price of a book by its number of pages.

public class Book extends LibraryItem implements LoanItem
{
	private String author;
	private String title;
	private int numPages;

	public Book(String ID, String author, String title, int numPages)
	{
		super("Book", ID);
		this.author = author;
		this.title = title;
		this.numPages = numPages;
	}

	@Override
	public double calculatePrice()
	{
		return numPages * 0.01; // One cent per page.
	}

	@Override
	public String toString()
	{
		return super.toString() + " - " + title + " by " + author;
	}
}