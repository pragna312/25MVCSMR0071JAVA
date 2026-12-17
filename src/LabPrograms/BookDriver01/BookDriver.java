package LabPrograms.BookDriver01;

class Book{

    //Instance variables
    int bookID;
    String bookName;
    String author;
    double price;

    //1.Default constructor
    Book() {
        bookID = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    //2.Parameterised constructor(4 parameters)
    Book(int bookID, String bookName, String author, double price) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    //3.overloaded constructor (2 parameters)
    Book(int bookID, String bookName) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = "Not Assigned";
        this.price = 0.0;
    }

    //4.overloaded constructor (3 parameters)
    Book(int bookID, String bookName,String author) {
        this.bookID = bookID;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //Display Method
    void display(){
        System.out.println("Book ID             : "+bookID);
        System.out.println("Book Name           : "+bookName);
        System.out.println("Book Author         : "+author);
        System.out.println("Price of the book   : "+price);
        System.out.println("-------------------------------");
    }
}
public class BookDriver {
    public static void main(String[] args) {
        //calling default constructor
        Book obj1=new Book();

        //calling parameterized constructor(4 parameters)
        Book obj2=new Book(102,"Java Programming","James Gosling",1000.02);

        //calling parameterized constructor(2 parameters)
        Book obj3=new Book(103,"Python Programming");

        //calling parameterized constructor(3 parameters)
        Book obj4=new Book(104,"Effective Java","Joshua");

        //Display all objects
        obj1.display();
        obj2.display();
        obj3.display();
        obj4.display();
    }
}