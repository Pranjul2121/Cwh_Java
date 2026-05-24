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
//public class cwh_57_default_methods {
//    public static void main(String[] args) {
//        MySmartPhone ms=new MySmartPhone();
//        ms.record4KVideo();
//        //ms.greet();--> Throws an error
//        String[] ar=ms.getNetwork();
//        for(String e:ar){
//            System.out.println(e);
//        }
//    }
//}
