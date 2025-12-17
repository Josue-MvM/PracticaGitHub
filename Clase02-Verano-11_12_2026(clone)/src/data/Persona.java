package data;

import java.util.LinkedList;

public class Persona<T> {
	
	private LinkedList<T> myList;
	
	public Persona(){
		this.myList= new LinkedList<T>();
	}

	public void add(T t) {
		this.myList.add(t);
		
	}
	
	public LinkedList<T>getAll(){
		return this.myList;
	}
	
}
