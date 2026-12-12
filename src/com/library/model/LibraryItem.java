package com.library.model;

import java.time.Year;

public abstract class LibraryItem {
    public static final int MIN_YEAR = 1450;
    private int id;
    private String title;
    private int year;

    public LibraryItem(int id, String title, int year) {
        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }

        if(year < MIN_YEAR || year > Year.now().getValue()){
            throw new IllegalArgumentException("Year must be a whole number between " + MIN_YEAR + " and " + Year.now().getValue() + ".");
        }

        this.id = id;
        this.title = title;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }


    public void setTitle(String title) throws IllegalAccessException {
                if(title == null || title.isBlank()){
                    throw new IllegalArgumentException("Title must not be blank");
            }
                this.title = title.trim();
    }

    public void setYear(int year){
        if(year < 1450 || year > 2026){
            throw new IllegalArgumentException("Year must be between 1450 and 2026");
        }
        this.year = year;
    }

    public abstract String getDetail();

    public String toString(){
        return "Title: " + title + " | Year: " + year;
    }
}
