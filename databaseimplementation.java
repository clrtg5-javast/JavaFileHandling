package FileHandling;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.SQLOutput;
import java.util.List;
import java.util.Scanner;

public class databaseimplementation {
    public static void main(String[]args) {
        options choices = new options();
        String choice = null;
        while(true){
            System.out.println("Enter How you want to Use your file : ");
            System.out.println("1)create data in the file");
            System.out.println("2)display data");
            System.out.println("3)Add new  Data in it");
            System.out.println("4)Delete File/certain line");
            System.out.println("5)quit");
            Scanner scan = choices.scanner;
            System.out.println("enter : ");

            choice = scan.nextLine();
            if (choice.equals("1")) {
                choices.addNewData();

            } else if (choice.equals("2")) {
                choices.readData();
            }
            else if(choice.equals("3")){
                choices.appendData();

            } else if (choice.equals("4")) {
                choices.deleteData();

            }
            else if(choice.equals("5") || choice.equals("quit")){
                scan.close();
                System.out.println("successfully quit the program");
                break;

            }
            else{
                System.out.println("Invalid Input");
            }

        }


    }
}
class options {
    File file = new File("myData");
    Scanner scanner = new Scanner(System.in);
    public void addNewData() {
        try (FileWriter fw = new FileWriter(file);) {

            System.out.println("Enter the Data You want to add below : ");
            String data = scanner.nextLine();
            fw.write(data);
        } catch (IOException e) {
            System.out.println("error while making file");
            e.printStackTrace();
        }

    }

    public void appendData() {
        try (FileWriter filewriter = new FileWriter(file,true)) {
            System.out.println("Enter What you want to add to your file : ");
            String appendedData = scanner.nextLine();
            filewriter.write(appendedData);
        } catch (IOException e) {
            System.out.println("some error");
            e.printStackTrace();

        }

    }

    public void readData() {
        try (Scanner scanner = new Scanner(file)) {
            System.out.println("Here is your what's present In Your File : ");
            while (scanner.hasNextLine()) {
                String datainfile = scanner.nextLine();
                System.out.println(datainfile + "\n");
            }

        } catch (IOException e) {
            System.out.println("error");
            e.printStackTrace();

        }
    }

    public void deleteData() {
        try {
            System.out.println("1) Delete Entire File");
            System.out.println("2) Delete Certain Data");
            String choice = scanner.nextLine();
            if (choice.equals("1") || choice.equals("delete entire file")) {
                file.delete();
                System.out.println(file.getName() + " is Deleted");

            } else {
                System.out.println("Write which line you want to delete : ");
                int linetodlt = scanner.nextInt(); //= 1
                String skip = scanner.nextLine();
                List<String> lines = Files.readAllLines(file.toPath());

                int index = linetodlt - 1; //=0
                if (index <= lines.size() && index >= 0) { //0<=
                    lines.remove(index);
                    Files.write(file.toPath(), lines);
                    System.out.println("Successfully deleted line");

                }else{
                    System.out.println("invalid Line");
                }
            }


        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();
        }

    }
}
