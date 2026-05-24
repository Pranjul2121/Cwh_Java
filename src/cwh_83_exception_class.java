//import java.util.Scanner;
//
//class MyException extends Exception{
//    @Override
//    public String toString(){
//        return " I am toString()";
//    }
//    @Override
//    public String getMessage(){
//        return " I am getMessage()";
//    }
//}
//
//class MaxAgeException extends Exception{
//    @Override
//    public String toString(){
//        return " Age cannot be greater then 100";
//    }
//    @Override
//    public String getMessage(){
//        return " make sure that the value of the entered is correct";
//    }
//}
//
//public class cwh_83_exception_class {
//    public static void main(String[] args) {
//        int a=8;
//        Scanner sc=new Scanner(System.in);
//        a= sc.nextInt();
//        if (a<9){
//           try{
//               throw new MyException(); //as there is the throw of the exception so the whole catch block will throw
////               throw new MaxAgeException();
//              // throw new ArithmeticException("This is an exception"); //this also we can use for it
//           } catch (Exception e) {
//               System.out.println(e.getMessage());
//               System.out.println(e.toString());
//               System.out.println(e);
//               e.printStackTrace(); // to know from  which line i got the error
//               System.out.println("finished");
//           }
//            System.out.println("yes finished");
//        }
//    }
//}
