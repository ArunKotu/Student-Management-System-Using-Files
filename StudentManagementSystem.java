import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class StudentManagementSystem {
    public static String FILE_NAME = "student.txt";
    public static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws IOException {
        System.out.println("Welcome to Student Mangement System");
        int choice;
        do {
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Display All Student");
            System.out.println("4. Display Particular Student");
            System.out.println("5. Exit");
             choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    deleteStudent();
                    break;
                case 3:
                    displayAllStudent();
                    break;
                case 4:
                    displayStudent();
                    break;
                default:
                    System.out.println("Invaid Input");
                    break;
            }
        } while (choice!=5);
    }
    private static void displayStudent() throws IOException {
        File file = new File(FILE_NAME);
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        System.out.println("Enter Student id: ");
        String id = sc.next();
        String line ;
        while ((line=bufferedReader.readLine())!=null) {
            String[] str = line.split(",");
            if(str[0].equals(id)){
                System.out.println("id,name,age,grade");
                System.out.println(line);
            }
        }
        bufferedReader.close();
    }
    private static void addStudent() throws IOException {
        File file = new File(FILE_NAME);
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file,true));
        System.out.println("Enter Id: ");
        String id = sc.next();
        System.out.println("Enter Student Name: ");
        String name = sc.next();
        System.out.println("Enter Student Age: ");
        String age = sc.next();
        System.out.println("Enter Student Grade: ");
        String grade = sc.next();
        bufferedWriter.append(id+","+name+","+age+","+grade);
        bufferedWriter.newLine();
        System.out.println("Student Saved SucessFully!");
        bufferedWriter.close();
    }
    private static void deleteStudent() throws IOException {
        System.out.println("Enter Student id: ");
        String id = sc.next();
        File file = new File(FILE_NAME);
        File file2 = new File("NEW_FILE.txt");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file2,true));
        String line;
        while ((line=bufferedReader.readLine())!=null) {
                String[] str = line.split(",");
                if(!str[0].equals(id)){
                    bufferedWriter.append(line+"\n");
                }
        }
        bufferedWriter.close();
        bufferedReader.close();
        file.delete();
        file2.renameTo(file);
        
    }
    private static void displayAllStudent() throws IOException {
        File file = new File(FILE_NAME);
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        System.out.println("id,name,age,grade");
        String line;
        while ((line = bufferedReader.readLine())!=null) {
            System.out.println(line);
        }
        
        bufferedReader.close();
    }
}
