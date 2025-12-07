package com.project;

import java.util.Random;

public class Book {
    private int isbn; // 主关键字 (国际标准书号)
    private String title;
    private String author;
    private String publisher;
    private double price; // 价格
    private int publishYear; // 出版年份

    public Book(int isbn, String title, String author, String publisher, double price, int publishYear) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.price = price;
        this.publishYear = publishYear;
    }

    public int getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getPublisher() { return publisher; }
    public double getPrice() { return price; }
    public int getPublishYear() { return publishYear; }

    public void setIsbn(int isbn) { this.isbn = isbn; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setPublisher(String publisher) { this.publisher = publisher; }
    public void setPrice(double price) { this.price = price; }
    public void setPublishYear(int publishYear) { this.publishYear = publishYear; }

    public static Book random(Random rnd) {
        int isbn = rnd.nextInt(900000) + 100000; // 100000-999999
        String[] authors = {"鲁迅", "巴金", "老舍", "曹雪芹", "金庸", "莫言", "余华", "王小波"};
        String[] words = {"人间", "世界", "春秋", "江湖", "故事", "传说", "回忆", "年华", "青春", "梦想"};
        String author = authors[rnd.nextInt(authors.length)];
        String title = words[rnd.nextInt(words.length)] + words[rnd.nextInt(words.length)];
        String[] publishers = {"人民文学出版社", "商务印书馆", "中华书局", "三联书店", "上海译文出版社"};
        String publisher = publishers[rnd.nextInt(publishers.length)];
        double price = 20.0 + rnd.nextDouble() * 80.0; // 20-100元
        int year = 1980 + rnd.nextInt(44); // 1980-2023
        return new Book(isbn, title, author, publisher, Math.round(price * 100.0) / 100.0, year);
    }

    @Override
    public String toString() {
        return String.format("Book{isbn=%d, title='%s', author='%s', publisher='%s', price=%.2f, year=%d}",
                isbn, title, author, publisher, price, publishYear);
    }
}
