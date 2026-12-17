class LibraryManagementSystem{
static int bookCount=0;
String isbn;
String title;
String author;
static{
System.out.println("Library Management System is Ready");
}
LibraryManagementSystem(String isbn,String title,String author){
this.isbn=isbn;
this.title=title;
this.author=author;
bookCount++;
}
void display(){
System.out.println("ISBN: "+isbn);
System.out.println("Title: "+title);
System.out.println("Author: "+author);
}
static void displayCount(){
System.out.println("Total Books: "+bookCount);
}
public static void main(String[] args){
LibraryManagementSystem b1=new LibraryManagementSystem("101","Java Programming","James");
LibraryManagementSystem b2=new LibraryManagementSystem("102","Python Programming","Guido");
LibraryManagementSystem b3=new LibraryManagementSystem("103","C Programming","Dennis");
b1.display();
b2.display();
b3.display();
displayCount();
}
}