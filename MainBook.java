class Book{
int bookID;
String title;
String author;
double price;
static int totalBooks=0;
public Book(int id,String t,String a,double p){
bookID=id;
title=t;
author=a;
price=p;
totalBooks++;
}
public void display(){
System.out.println("Book ID: "+bookID);
System.out.println("Book Title: "+title);
System.out.println("Author: "+author);
System.out.println("Price: "+price);
}
public boolean search(int id){
if(this.bookID==id){
return true;
}else{
return false;
}
}
public boolean search(String t){
if(this.title.equals(t)){
return true;
}else {
return false;
}
}
public Book getCostlierBook(Book otherBook){
if(this.price>otherBook.price0[
return this;
}else{
return otherBook;
}
}
public class Main {
public static void main(String[] args) {
Book b1 = new Book(101, "Java Basics", "John", 250.00);
Book b2 = new Book(102, "Java Advanced", "Alice", 300.0);
System.out.println("Displaying Books:");
b1.display();
b2.display();
System.out.println("Total Books Created: " + Book.totalBooks);
if (b2.search(102)) {
System.out.println("Book found!");
}
 System.out.println("Searching for Title 'Java Basics':");
if (b1.search("Java Basics")) {
System.out.println("Book found!");
[        System.out.println("Finding costlier book between b1 and b2:");
        Book expensiveBook = b1.getCostlierBook(b2);
        System.out.println("The costlier book is: " + expensiveBook.title);
    }
}

