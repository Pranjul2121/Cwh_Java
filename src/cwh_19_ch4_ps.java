//import java.util.Scanner;
//public interface cwh_19_ch4_ps {
//    public static void main(String[] args) {

        //Question 1
//        int a=10;
//        if(a==11){
//            System.out.println("i am 11");
//        }
//        else{
//            System.out.println("i am not 11");
//        }

   //Question 2

//       byte m1,m2,m3;
//       Scanner sc=new Scanner(System.in);
//        System.out.println("Enter your marks in physics:");
//        m1=sc.nextByte();
//        System.out.println("Enter your marks in Chemistry:");
//        m2=sc.nextByte();
//        System.out.println("Enter your marks in Maths:");
//        m3= sc.nextByte();
//
//        float avg=(m1+m2+m3)/3.0f;
//        System.out.println("Yours Overall percentage is :" +avg);
//        if(avg>=40 && m1>=33 && m2>=33 && m3>=33){
//            System.out.println("Congratulation!,You have been promoted");
//        }
//        else{
//            System.out.println("Soory!,you have not been promoted! Please try again later");
//        }


//Question 3
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter your income in lakhs per annum:");
//        float tax =0;
//        float income = sc.nextFloat();
//        if (income <= 2.5) {
//            tax = tax + 0;
//        }
//        if (income > 2.5f && income <= 5.0f) {
//            tax = tax + (income - 2.5f) * 0.05f;
//        }
//        else if (income > 5.0f && income <= 10.0f) {
//            tax = tax + (5.0f - 2.5f) * 0.05f;
//            tax = tax + (income - 5.0f) * 0.2f;
//        }
//        else if (income > 10.0f) {
//            tax = tax + (5.0f - 2.5f) * 0.05f;
//            tax = tax + (10.0f - 5.0f) * 0.2f;
//            tax = tax + (income - 10.0f) * 0.3f;
//        }
//
//        System.out.println("The total tax paid by the employee is:" + tax);

        //Qustion 4

//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter number from 1 to 7 to find out the day:");
//        int day=sc.nextInt();
//        switch(day){
//            case 1 -> System.out.println("Monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("wednesday");
//            case 4 -> System.out.println("Thrusday");
//            case 5 -> System.out.println("friday");
//            case 6 -> System.out.println("saturday");
//            case 7 -> System.out.println("sunday");
//            default -> System.out.println("not  a day for u");
//        }

        //Question 5
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter year to check wheather a year is leap year or not:");
//        int year = sc.nextInt();
//        if ((year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0)) {
//            System.out.println(year + " is leap year");
//        } else {
//            System.out.println(year + " is not a leap year");
//        }

        // Question 6

//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the website:");
//        String website = sc.next();
//        if (website.endsWith(".org")) {
//            System.out.println("This is organisational websites");
//        } else if (website.endsWith(".com")) {
//            System.out.println("This is a commercial websites");
//        } else if (website.endsWith(".in")) {
//            System.out.println("This is a Indian websites");
//        }
//



//    }
//}
