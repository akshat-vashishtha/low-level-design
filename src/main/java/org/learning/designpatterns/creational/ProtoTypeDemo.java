package org.learning.designpatterns.creational;

public class ProtoTypeDemo {

    public static void main(String[] args) {
        Book originalBook = new Book(1, "23-11-2005", new Author("Robert Frost"));
        Book protoTypeBook = originalBook.copy();
        //protoTypeBook.getAuthor().setName("Sahil");

        System.out.println("Original Book :: " + originalBook);
        System.out.println("ProtoType Book :: " + protoTypeBook);
    }

}

interface Prototype<T> {
    T copy();
}

class Book implements Prototype<Book> {

    private int id;
    private String publishedDate;
    private Author author;

    public Book(int id, String publishedDate, Author author) {
        this.id = id;
        this.publishedDate = publishedDate;
        this.author = author;
    }

    public Book(Book book) {
        this.id = book.getId();
        this.publishedDate = book.getPublishedDate();
        this.author = book.getAuthor().copy(); // Deep Copy
    }

    @Override
    public Book copy() {
        return new Book(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPublishedDate() {
        return publishedDate;
    }

    public void setPublishedDate(String publishedDate) {
        this.publishedDate = publishedDate;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", publishedDate='" + publishedDate + '\'' +
                ", author=" + author.getName() +
                '}';
    }
}

class Author implements Prototype<Author> {

    private String name;

    public Author(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Author copy() {
        return new Author(this.name);
    }
}