package edu.monmouth.library;

public class Journal implements LibraryItem{
	public String title;
	public String editor;
	public int volume;
	public StatusType status;
	
	public Journal(String title, String editor, int volume, StatusType status) throws JournalException{
		setTitle(title);
		setEditor(editor);
		setVolume(volume);
		setStatus(status);
	}
	@Override
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String title) throws JournalException{
		if(title.length()==0||title==null){
			throw new JournalException("Input Valid Arguments Title");
		}
		this.title = title;
	}
	
	public String getEditor() {
		return editor;
	}
	
	public void setEditor(String editor) throws JournalException{
		if(editor.length()==0||editor==null){
			throw new JournalException("Input Valid Arguments editor");
		}
		this.editor = editor;
	}
	
	public int getVolume() {
		return volume;
	}
	
	public void setVolume(int volume) throws JournalException{
		if(volume<JournalConstants.MIN_VOLUME){
			throw new JournalException("Input Valid Arguments volume");
		}
		this.volume = volume;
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
		return "Journal [title=" + title + ", editor=" + editor + ", volume=" + volume + ", status=" + status + "]";
	}
}
