package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed;
    private String borrowerName;
    public Magazine(int id, String title, int year, int issueNumber) {
        super(id, title, year);
        this.issueNumber = issueNumber;
    }

    public void setIssueNumber(int n){
        if(n <= 0){
            throw new IllegalArgumentException("Number must be greater than 0");
        }
        this.issueNumber = n;
    }

    @Override
    public void borrow(String name) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Borrower name must not be blank");
        }
        if(borrowed){
            throw new IllegalStateException("Magazine is already borrowed");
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
        if (borrowed) {
            status = "Borrowed by " + borrowerName;
        } else {
            status = "Available";
        }

        return "Title: " + getTitle()
                + ", Year: " + getYear()
                + ", Issue: " + issueNumber
                + ", Status: " + status;
    }

    @Override
    public String toString(){
        return getDetail();
    }
}
