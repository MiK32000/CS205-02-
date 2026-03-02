package edu.monmouth.library;

public class ListLibraryNode {
	/* add a reference to a LibraryNode named head */
	public LibraryNode head;
	public int size;
	
	public ListLibraryNode() {
	}
	public LibraryNode removeFirst() {
		if(this.isEmpty()) {
			return null;
		}
		else if(head.getNext()==null) {
		LibraryNode removedNode = head;
		size--;
		return removedNode;
		}
		else {
			LibraryNode removedNode = head;
			head = head.getNext();
			size--;
			return removedNode;
		}
	}
	public LibraryNode first() {
		return head;
	}
  	public LibraryNode last() {
  		if(head == null) {
  			return null;
  		}
  		else if(size==1) {
  			return head;
  		}
  		while(head.getNext()!=null) {
			head = head.getNext();
		}
  		return head;
	}
	public void insert(LibraryItem element) {
		LibraryNode newNode = new LibraryNode(element);
		newNode.setNext(head);
		head = newNode;
		size++;
	}
	public void insertEnd(LibraryItem element) {
		if(this.isEmpty()) {
			head = new LibraryNode(element);
			size++;
		}
		else {
			LibraryNode currect = head;
			while(currect.getNext()!=null) {
				currect = currect.getNext();
			}
			currect.setNext(new LibraryNode(element));
			size++;
		}
	}
	public boolean isEmpty() { 
		if(head==null) {
			return true;
		}
		else {
			return false;
		}
	}
	public int size() {
		return size;
	}
	public void clear() {
		head = null;
		size=0;
	}
	@Override
  	public String toString() {
		StringBuilder result = new StringBuilder();
		LibraryNode current = head;
		while(current!=null) {
			result.append(current.getInfo());
			current = current.getNext();
		}
		return result.toString();
	}
}
