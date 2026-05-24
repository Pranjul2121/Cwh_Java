//
//class Library{
//    String[] books;
//    int no_of_books;

//   // constructor
//    Library(){
//       this.books=new String[100];
//       this.no_of_books=0;//initialisation as 0
//   }
//
//    void addBook(String book){
//        this.books[no_of_books]=book;
//        no_of_books++; //or lete jayega  fir bdhta jayega
//        System.out.println(book + " has been added!"); //sbka print krte jaayega
//    }
//
//
//     public void showAvailableBooks(){
//         System.out.println("Available Books are:");
//         for(String book:this.books){
//             if(book==null){
//                 continue;
//             }
//             System.out.println("* " + book); //like int e so printing e in this in for each loop
//         }                                    //for each ka print kr diya book
//
//    }
//
//
//    void issueBook(String book){
//        for(int i=0;i<this.books.length;i++){
//            if(this.books[i].equals(book)){
//                System.out.println("The book has been issued!");
//                this.books[i]=null;
//                return;
//            }
//
//        }
//        System.out.println("This book does not exist");
//    }
//
//
//   void returnBook(String book){
//       addBook(book);
//   }
//}
//
//public class cwh_51_ex4 {
//    public static void main(String[] args) {
//        //You have to implement library using java class library
//        //Methods:addBook,issueBook,returnBook,showAvailableBooks
//        //Properties:Array to store the available books,
//        //array to store the issued books
//
//        Library centralLibrary=new Library();
//         centralLibrary.addBook("Think and Grow Rich");
//         centralLibrary.addBook("Algorithm");
//         centralLibrary.addBook("C++");
//         centralLibrary.showAvailableBooks();
//         centralLibrary.issueBook("C++");
//         centralLibrary.showAvailableBooks();
//         centralLibrary.returnBook("C++");
//         centralLibrary.showAvailableBooks();
//
//
//    }
//}
