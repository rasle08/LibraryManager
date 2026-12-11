package com.library.model;

public abstract class LibraryItem {
    private int id;
    private String name;
    private int year;

    public LibraryItem(int id, String name, int year) {
        this.id = id;
        this.name = name;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int year() {
        return year;
    }

    public String toString(){

    }
}
