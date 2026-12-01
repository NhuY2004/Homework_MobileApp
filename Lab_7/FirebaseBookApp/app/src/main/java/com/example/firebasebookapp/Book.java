package com.example.firebasebookapp;

public class Book {
    private String bookTitle;
    private String bookISBN;
    private String bookPrice;
    private String key;

    public Book() {
    }

    public Book(String bookTitle, String bookISBN, String bookPrice) {
        this.bookTitle = bookTitle;
        this.bookISBN = bookISBN;
        this.bookPrice = bookPrice;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBookISBN(String string) {
        return bookISBN;
    }

    public void setBookISBN(String bookISBN) {
        this.bookISBN = bookISBN;
    }

    public String getBookPrice(float v) {
        return bookPrice;
    }

    public void setBookPrice(String bookPrice) {
        this.bookPrice = bookPrice;
    }
}
