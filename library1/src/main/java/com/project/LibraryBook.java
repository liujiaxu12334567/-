package com.project;

import java.util.Random;

public class LibraryBook {
    private int bookId; // 主关键字 (图书ID)
    private String title;
    private String author;
    private String isbn;
    private int copies; // 馆藏数量
    private int publishYear;

    public LibraryBook(int bookId, String title, String author, String isbn, int copies, int publishYear) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;
        this.publishYear = publishYear;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getCopies() { return copies; }
    public int getPublishYear() { return publishYear; }

    public void setBookId(int bookId) { this.bookId = bookId; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setCopies(int copies) { this.copies = copies; }
    public void setPublishYear(int publishYear) { this.publishYear = publishYear; }

    public static LibraryBook random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000; // 1000-9999
        String[] authors = {"鲁迅", "巴金", "老舍", "茅盾", "沈从文", "钱钟书", "张爱玲", "余华"};
        String[] prefixes = {"论", "谈", "说", "忆", "追", "寻", "读", "看"};
        String[] subjects = {"人生", "世界", "时代", "历史", "文化", "社会", "艺术", "科学"};
        String author = authors[rnd.nextInt(authors.length)];
        String title = prefixes[rnd.nextInt(prefixes.length)] + subjects[rnd.nextInt(subjects.length)];
        String isbn = "978-7-" + String.format("%04d", rnd.nextInt(10000)) + "-" + String.format("%03d", rnd.nextInt(1000));
        int copies = 1 + rnd.nextInt(10); // 1-10本
        int publishYear = 1990 + rnd.nextInt(34); // 1990-2023
        return new LibraryBook(id, title, author, isbn, copies, publishYear);
    }

    @Override
    public String toString() {
        return String.format("LibraryBook{id=%d, title='%s', author='%s', isbn='%s', copies=%d, year=%d}",
                bookId, title, author, isbn, copies, publishYear);
    }
}
