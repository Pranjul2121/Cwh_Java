//interface Bicycle{
//    int a=45;
//    void applyBrake(int decrement);
//    void speedUp(int increment);
//}
//interface HornBicycle{
//   void blowHornK3g();
//   void blowHornmhn();
//}
//class AvonCycle implements Bicucle,HornBicycle{
//    void blowHorn(){
//        System.out.println("pee poo pee poo");
//    }
//
//    @Override
//    public void applyBrake(int decrement) {
//        System.out.println("Applying brake");
//    }
//
//    @Override
//    public void speedUp(int increment) {
//        System.out.println("Applying speedup");
//    }
//    public void blowHornK3g(){
//        System.out.println("kabhi khusi kabhi gam");
//    }
//    public void blowHornmhn(){
//        System.out.println("main hoon naa popo po po po ");
//    }
//}
//public class cwh_54_Interfaces {
//    public static void main(String[] args) {
//        AvonCycle cycle=new AvonCycle();
//        cycle.applyBrake(1);
//        //you can create properties in interfaces
//        System.out.println(cycle.a);
//        //you cannot modify the properties in interfaces as they are final
//        //cycle.a=454;
//        cycle.blowHornK3g();
//        cycle.blowHornmhn();
//    }
//}
