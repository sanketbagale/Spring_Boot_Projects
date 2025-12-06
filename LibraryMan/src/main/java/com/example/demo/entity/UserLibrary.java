package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
@Entity
public class UserLibrary {
   //Authors, Books, Borrowers
	
	@Id
	private int id;
	private String Authors;
	private String Books;
	private String Borrowers;
	
	public UserLibrary() {
		// TODO Auto-generated constructor stub
	}

	public UserLibrary(int id, String authors, String books, String borrowers) {
		//super();
		this.id = id;
		this.Authors = authors;
		this.Books = books;
		this.Borrowers = borrowers;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAuthors() {
		return Authors;
	}

	public void setAuthors(String authors) {
		Authors = authors;
	}

	public String getBooks() {
		return Books;
	}

	public void setBooks(String books) {
		Books = books;
	}

	public String getBorrowers() {
		return Borrowers;
	}

	public void setBorrowers(String borrowers) {
		Borrowers = borrowers;
	}

	@Override
	public String toString() {
		return "User [id=" + id + ", Authors=" + Authors + ", Books=" + Books + ", Borrowers=" + Borrowers + "]";
	}
	
	
	
	
	
}
