//interface MyCamera{
//    void takeSnap();
//    void recordVideo();
//    private void greet(){
//        System.out.println("Good Morning");
//    }
//    default void record4KVideo(){
//        greet();
//        System.out.println("Recording in 4k...."); //added the default method if default is not there so this is necesassary to be called in the class
//    }                                              //by default it is called here
//}
//interface MyWifi{
//    String[] getNetwork();
//    void connectToNetwork(String network);
//}
//class MyCellPhone{
//    void callNumber(int phoneNumber){
//        System.out.println("Calling " + phoneNumber);
//    }
//    void pickCall(){
//        System.out.println("Connecting...");
//    }
//}
//class MySmartPhone extends MyCellPhone implements MyCamera,MyWifi{
//    public void takeSnap(){
//        System.out.println("Taking snap");
//    }
//    public void recordVideo(){
//        System.out.println("Taking Video");
//    }
////    public void record4KVideo(){   // this overrides the above
////        System.out.println("Recording in the 4k ma'am............");
////    }
//    public String[] getNetwork(){
//        System.out.println("Getting list of the networks");
//        String[] networkList={"harry","Prashanth","Anjali"};
//    return networkList;
//    }
//    public void connectToNetwork(String network){
//        System.out.println("Connecting to " + network);
//    }
//}
//public class cwh_59_Polymorphism {
//    public static void main(String[] args) {
//       MyCamera cam1=new MySmartPhone(); //This is the smartphone but use it as camera
//        //because we have use camera reference that is why
////       cam1.getNetwork(); --> not allowed
//        cam1.record4KVideo();//only mycamera m jo hoga usi ko use kr skte ho
//        MySmartPhone s=new MySmartPhone();
//        s.recordVideo();
//        s.getNetwork();
//        s.callNumber(5215842);
//
//        }
//    }
//
