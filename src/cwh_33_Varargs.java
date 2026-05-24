//public class cwh_33_Varargs {
//    static int sum(int a,int b){
//        return a+b;
//    }
//     static int sum(int a,int b,int c){
//        return a+b+c;
//    }
//     static int sum(int a,int b,int c,int d){
//        return a+b+c+d;
//    }
//********************************************************NINJA TECNIQUE ******************************************************************************************************
//    static int sum(int ...arr){
//        Available as int [] arr;
//        int result=0;
//        for(int a:arr){
//            result += a;
//        }
//        return result;
//    }
//    public static void main(String[] args) {
//
//        System.out.println("Welcome to  varargs tutorial");
//        System.out.println("The sum of 4 and 5 is:" + sum(4,5));
//        System.out.println("The sum of 4,5,6 is:" + sum(4,5,6));
//        System.out.println("The sum of 4,5,6,7 is:" + sum(4,5,6,7));

//
//    static int sum(int x,int ...arr){  //compulsuring that one arugument is needed if not given than it will show the error
//       Available as int [] arr;
//        int result=x;
//        for(int a:arr){
//            result += a;
//        }
//        return result;
//    }
//    public static void main(String[] args) {
//
//        System.out.println("Welcome to  varargs tutorial");
//            System.out.println("The sum of 4 and 5 is:" + sum(1));
//        System.out.println("The sum of 4 and 5 is:" + sum(4,5));
//        System.out.println("The sum of 4,5,6 is:" + sum(4,5,6));
//        System.out.println("The sum of 4,5,6,7 is:" + sum(4,5,6,7));
//
//
//
//
//    }
//}
