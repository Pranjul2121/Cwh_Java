//import java.io.File;
//import java.io.FileNotFoundException;
//import java.io.FileWriter;
//import java.io.IOException;
//import java.util.Scanner;
//
//public class cwh_111_file {
//    public static void main(String[] args) {
//        //code to create a new file
////        File myFile=new File("cwh111file.txt");
////        try {
////            myFile.createNewFile();
////        } catch (IOException e) {
////            System.out.println("Unable to create this file");
////            throw new RuntimeException(e);
////        }
//
//        //code to write to a file
////        try {
////            FileWriter fileWriter=new FileWriter("cwh111file.txt");
////            fileWriter.write("This is the first file from this java course\nOkay now bye");
////            fileWriter.close();
////        } catch (IOException e) {
////            throw new RuntimeException(e);
////        }
//
//        //read to a file
////        File myFile=new File("cwh111file.txt");
////        try {
////            Scanner sc=new Scanner(myFile);
////            while(sc.hasNextLine()){
////                String Line =sc.nextLine();
////                System.out.println(Line);
////            }
////            sc.close();
////        } catch (FileNotFoundException e) {
////            throw new RuntimeException(e);
////        }
//
//        //Delete a file
////        File myFile=new File("cwh111file.txt");
////        if(myFile.delete()){
////            System.out.println("I have Deleted : " + myFile.getName());
////        }
////        else{
////            System.out.println("Some problem occured while deleting  the file");
////        }
//
//    }
//}
