// Student Name :		Kyle Wilson
// Student Id Number :	C00242634
// Date :				27/11/2026
// Purpose :			Create a book and a CD and display their loan prices.

public class LibraryTest
{
	public static void main(String[] args)
	{
		LibraryItem[] items = new LibraryItem[2];
		LoanItem loanItem;
		int index;

		items[0] = new Book("B01", "Mae Byrne", "Winter Stories", 250);
		items[1] = new CD("C01", "The Harbour Lights", "First Session", 12);

		for (index = 0; index < items.length; index++)
		{
			loanItem = (LoanItem) items[index];
			System.out.println(items[index]);
			System.out.printf("Loan price: EUR %.2f%n", loanItem.calculatePrice());
		}
	}
}