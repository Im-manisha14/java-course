public class Book {
  String title;
  int pages;

  Book(String title, int pages){
    this.title=title;
    this.pages=pages;
  }

  String displayInfo(){
    return this.title + " " + (this.pages);
  } 
}
class Library{
  String name;
  int year;
  Book[] books;

  Library(String name, int year, Book[] books){
    this.name=name;
    this.year=year;
    this.books=books;
  }
  void displayInfo(){
    System.out.println("The " + this.year + " " + this.name);
    System.out.println("Books available:");
    for(Book book : books){
      System.out.println(book.displayInfo());
    }
  }

}
class BookMain{
  public static void main(String[] args){
    Book book1=new Book("Alone",450);
    Book book2=new Book("Can we be strangers again",300);
    Book book3=new Book("The secret",250);
    
    Book[] books={book1,book2,book3};
    Library library=new Library("City Library",1990,books);
    library.displayInfo();

  }
}
