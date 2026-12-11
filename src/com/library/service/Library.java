package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;

import java.util.ArrayList;
import java.util.List;

public class Library{
    private ArrayList<LibraryItem> items;
    private int nextId;

    public Library() {
        this.items = new ArrayList<>();
        this.nextId = 1;
    }

    public int generateId() {
        int id = this.nextId;
        this.nextId++;
        return id;
    }

    public void add(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item must not be blank");
        }
        this.items.add(item);
    }

    public boolean remove(int id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public LibraryItem getById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> getAll() {
        return items;
    }

    public List<LibraryItem> search(String keyword) {
        List<LibraryItem> results = new ArrayList<>();
        if (keyword == null || keyword.isBlank()) {
            return results;
        }

        String lowerKeyword = keyword.trim().toLowerCase();

        for (LibraryItem item : items) {
            String title = item.getTitle();
            if (title != null && title.toLowerCase().contains(lowerKeyword)) {
                results.add(item);
            } else if (item instanceof Book) {
                Book book = (Book) item;
                String author = book.getAuthor();
                if (author != null && author.toLowerCase().contains(lowerKeyword)) {
                    results.add(item);
                }
            }
        }

        return results;
    }
}