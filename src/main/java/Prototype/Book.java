package Prototype;

public class Book implements Prototype<Book>{

    private String title;
    private Author author;

    public Book(String title, Author author) {
        this.title = title;
        this.author = author;
    }


    public Book(Book original){
        this.title = original.title;
        this.author = new Author(original.author);  //Deep Copy new Object of author created
    }

    @Override
    public Book clone() {
        return new Book(this);

    }

    public Author getAuthor() {
        return author;
    }

    public void showDetails(){
        System.out.println("Book Title: " + title);
        System.out.println("Author Name: " + author.getName());
    }

}
