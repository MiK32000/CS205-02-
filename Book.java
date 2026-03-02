package edu.monmouth.library;

public class Book implements LibraryItem{
	public String title;
	public String author;
	public int pages;
	public StatusType status;
	
	public Book(String title, String author, int pages, StatusType status) throws BookException{
		setTitle(title);
		setAuthor(author);
		setPages(pages);
		setStatus(status);
	}
	@Override
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) throws BookException{
		if(title.length()==0||title==null){
			throw new BookException("Input Valid Arguments Title");
		}
		this.title = title;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public void setAuthor(String author) throws BookException{
		if(author.length()==0||author==null){
			throw new BookException("Input Valid Arguments Author");
		}
		this.author = author;
	}
	
	public int getPages() {
		return pages;
	}
	
	public void setPages(int pages) throws BookException{
		if(pages<BookConstants.MIN_PAGES){
			throw new BookException("Input Valid Arguments Pages");
		}
		this.pages = pages;
	}
	
	public StatusType isStatus() {
		return status;
	}
	
	public void setStatus(StatusType status) {
		this.status = status;
	}

	@Override
	public StatusType isAvailible() {
		return status;
	}

	@Override
	public void borrowItem() {
		setStatus(StatusType.BORROWED);
	}

	@Override
	public void returnItem() {
		setStatus(StatusType.ONSHELF);
	}
	@Override
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", pages=" + pages + ", status=" + status + "]";
	}

}
