package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowerName;

    public Book(int id, String title, int year, String author, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.borrowerName = "";
    }

    public String getAuthor(){
        return author;
    }

    public String getGenre(){
        return genre;
    }

    public String getBorrowerName(){
        return borrowerName;
    }

    public void setAuthor(String author){
        if(author == null || author.isBlank()){
            throw new IllegalArgumentException("Author must not be blank");
        }
        this.author = author.trim();
    }

    public void setGenre(String genre){
        if(genre == null || genre.isBlank()){
            throw new IllegalArgumentException("Author must not be blank");
        }
        this.genre = genre.trim();
    }


    @Override
    public void borrow(String name) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Borrower name must not be blank");
        }
        if(borrowed){
            throw new IllegalStateException("Book is already borrowed");
        }
        this.borrowed = true;
        this.borrowerName = name.trim();
    }

    @Override
    public void returnItem() {
        this.borrowed = false;
        this.borrowerName = "";
    }

    @Override
    public boolean isBorrowed() {
        return borrowed;
    }

    @Override
    public String getDetail() {
        String status;
        if(borrowed){
            status = "Borrowed by: " + borrowerName;
        }else{
            status = "Available";
        }

        return "Title: " + getTitle()
                + ", Author: " + author
                + ", Year: " + getYear()
                + ", Genre: " + genre
                + ", Status: " + status;
    }

    @Override
    public String toString(){
        return getDetail();
    }
}
