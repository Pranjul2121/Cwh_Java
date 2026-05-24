//class MyNewThr1 extends Thread{
//       public void run(){
//           int i=0;
//           while(true){
//    //                System.out.println("I am a thread");
//                System.out.println(i + " " + "Thank you" );
//
//               try {
//                   Thread.sleep(455);
//               } catch (InterruptedException e) {
//                   throw new RuntimeException(e);
//               }
//               i++;
//            }
//    }
//}
//class MyNewThr2 extends Thread{
//        public void run(){
//                    while(true){
//    //                System.out.println("I am a thread");
//                System.out.println("Thank you BABY:");
//            }
//    }
//}
//public class cwh_75_Thread_method {
//    public static void main(String[] args) {
//        MyNewThr1 t1=new MyNewThr1();
//        MyNewThr2 t2=new MyNewThr2();
//          t1.start();
////        try{
////            t1.join();//it will throw exception when running now we are intrrupted exception ko handle krna h
////        }catch(Exception e){
////            System.out.println(e);
////        }
//         t2.start();
//
//    }
//}
