//
//class InvalidInputException extends Exception{
//    @Override
//    public String toString(){
//        return "Cannot add 8 And 9";
//    }
//    @Override
//    public String getMessage(){
//        return " I am getMessage()";
//    }
//}
//class  CannotDivideByZeroException extends Exception{
//    @Override
//    public String toString(){
//        return "Cannot divide by 0";
//    }
//    @Override
//    public String getMessage(){
//        return " I am getMessage()";
//    }
//}
//class  MaxInputException extends Exception{
//    @Override
//    public String toString(){
//        return "Input cannot be greater than 100000";
//    }
//    @Override
//    public String getMessage(){
//        return " I am getMessage()";
//    }
//}
//class  MaxMultiplyInputException extends Exception{
//    @Override
//    public String toString(){
//        return "Input cannot be greater than 7000 while multiplying";
//    }
//    @Override
//    public String getMessage(){
//        return " I am getMessage()";
//    }
//}
//    class CustomCalculator{
//        double add(double a,double b) throws InvalidInputException, MaxInputException{
//            if(a>100000 || b>100000){
//                throw new MaxInputException();
//            }
//            if(a==8 || b==9){
//                throw new InvalidInputException();
//            }
//            return a+b;
//        }
//        double sub(double a,double b)throws MaxInputException{
//            if(a>100000 || b>100000){
//                throw new MaxInputException();
//            }
//            return a-b;
//        }
//        double mul(double a,double b)throws MaxInputException,MaxMultiplyInputException{
//            if(a>100000 || b>100000){
//                throw new MaxInputException();
//            }
//            else if(a>7000 || b>7000){
//                throw new MaxMultiplyInputException();
//            }
//            return a*b;
//        }
//        double div(double a,double b) throws CannotDivideByZeroException, MaxInputException {
//            if(a>100000 || b>100000){
//                throw new MaxInputException();
//            }
//
//            if(b==0){
//                throw new CannotDivideByZeroException();
//            }
//            return a/b;
//        }
//    }
//    public class cwh_87_excercise {
//        public static void main(String[] args) throws InvalidInputException , CannotDivideByZeroException , MaxInputException ,MaxMultiplyInputException{
//            //CALCULATOR
//        /*
//        To create a custom calculator which throws the following operations:
//        Addition,multiplication,division,substraction
//        which throws the following exceptions:
//        invalid input exception ex:8/9
//        cannot divide by 0 exception
//        Max input exception if any of the input is greater than input is greater than 100000
//        Max multiplier reached exception-dont allow any multiplication input to be greater than 7000
//        */
//
//            CustomCalculator c = new CustomCalculator();
//            //c.add(8, 9);
//            //c.div(6,0);
//            //c.div(600000000,40);
//            c.mul(5,9888);
//        }
//    }
//
//
