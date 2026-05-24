////PS1-2
////    abstract class Pen{
////    abstract void write();
////    abstract void refill();
////}
////class FountainPen extends Pen{
////    void write(){
////        System.out.println("Write");
////    }
////    void refill(){
////        System.out.println("Refill");
////    }
////    void changeNip(){
////        System.out.println("changing the nip");
////    }
////}
//
////PS3
//class Monkey{
//    void jump(){
//        System.out.println("Jumping...");
//    }
//    void bite(){
//        System.out.println("biting...");
//    }
//}
//
//interface BasicAnimal{
//    void eat();
//    void sleep();
//}
//
//class Human extends Monkey implements BasicAnimal{
//    void speak(){
//        System.out.println("Hello sir...");
//    }
//    public void sleep(){
//        System.out.println("Sleeping...");
//    }
//    public void eat(){
//        System.out.println("Eating...");
//    }
//}
//
//
////PS 5
//
//public class cwh_60_Ch11_ps {
//    public static void main(String[] args) {
//       //PS 1-2
////        FountainPen pen=new FountainPen();
////        pen.changeNip();
//
//    //PS3
////    Human ha=new Human();
////    ha.sleep();
//
//        //PS5
//   Monkey m1=new Human();
////   m1.speak();--> cannot use speak method because the refrence is monkey which does not have speak method
//
//        BasicAnimal lovish=new BasicAnimal();
////        lovish.speak();--> error
//        lovish.eat();
//        lovish.sleep();
//
//
//
//
//
//
//
//
//
//    }
//}
