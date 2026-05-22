package com.example.demo;

public class Books {

    // 書籍屬性
    private int bookId;
    private String title;
    private String author;
    private boolean isBorrowed;

    // 建構子
    public Books(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }

    // Getter
    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    // Setter
    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    // 顯示資料
    public void displayBook() {
        System.out.println("書籍編號：" + bookId);
        System.out.println("書名：" + title);
        System.out.println("作者：" + author);
        System.out.println("是否借出：" + isBorrowed);
    }
}
