package com.library.model;

public interface Borrowable {
    borrow(String name);
    returnItem();
    isBorrowed();
}
