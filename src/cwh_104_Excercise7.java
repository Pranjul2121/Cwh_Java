//import java.util.ArrayList;
//
//class Book{
//    public String name,author;
//
//    public Book(String name, String author) {
//        this.name = name;
//        this.author = author;
//    }
//
//    @Override
//    public String toString() {
//        return "Book{" +
//                "name='" + name + '\'' +
//                ", author='" + author + '\'' +
//                '}';
//    }
//}
//class MyLibrary{
//    public ArrayList<Book> books;
//    public MyLibrary(ArrayList<Book> books){
//        this.books=books;
//    }
//    public void addBook(Book book){
//        System.out.println("The book has been added to the library");
//        this.books.add(book);
//    }
//    public void issueBook(Book book,String issued_to){
//        System.out.println("The book has been issued from the library" + issued_to);
//        this.books.remove(book);
//    }
//    public void returnBook(Book b){
//        System.out.println("The book has been returned"a);
//        this.books.add(b);
//    }
//}
//
//public class cwh_104_Excercise7 {
//    public static void main(String[] args) {
//        /*
//         Create a library management system which is capable of issuing books to the students
//         Books should have info like:
//        1 book name
//        2 Book author
//        3 Issued book
//        4 Issued on
//        user should be able to add books return issued books issue books
//        assume that  all the users are registered with their names is the central database
//        */
//        ArrayList<Book> bk=new ArrayList<>();
//        Book b1=(new Book("Algorithm","CVB1"));
//        bk.add(b1);
//        Book b2=(new Book("DSA","CVB1"));
//        bk.add(b2);
//        Book b3=(new Book("MNB","CVB1"));
//        bk.add(b3);
//
//
//        MyLibrary l=new MyLibrary(bk);
//        System.out.println(l.books);
//        l.issueBook(b3," Pranjul");
//        System.out.println(l.books);
//    }
//}
