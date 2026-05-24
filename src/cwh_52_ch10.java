//class Circle{
//    public int radius;
//    Circle(){
//        System.out.println("I am Circle non-parameterized constructor:");
//    }
//
//    Circle(int r){
//        System.out.println("I am Circle parameterized constructor:");
//       this.radius=r;
//   }
//
//    public double area(){
//        return Math.PI*this.radius*this.radius;
//    }
//}
//class Cylinder extends Circle{
//    Cylinder(int r,int h){
//        super(r); //Circle ka constructor run if this is not there then it will print default constructor from the circle class
//        System.out.println("I am cylinder parameterized constructor:");
//        this.height=h;
//    }
//    public int height;
//    public double volume(){
//        return Math.PI*this.radius*this.radius*height;
//    }
//
//        }
//public class cwh_52_ch10 {
//    public static void main(String[] args) {
//        //PS1
////        Circle objC=new Circle(12);
//        Cylinder obj=new Cylinder(12,20);
//        System.out.println(obj.volume());
//    }
//}
