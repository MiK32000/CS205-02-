package edu.monmouth.library;

public interface LibraryItem {
	public String getTitle();
	public StatusType isAvailible();
	public void borrowItem();
	public void returnItem();
}
