
import java.io.File;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class Driver {
    public static void main(String[] args) {

        GenQueue<Integer> intQueue = new GenQueue<>();

        intQueue.enqueue(10);
        intQueue.enqueue(20);
        intQueue.enqueue(30);
        intQueue.enqueue(40);
        intQueue.enqueue(50);

        System.out.println("Dequeing Integers");
        while (!intQueue.empty()) {
            System.out.println(intQueue.dequeue());

        }

        GenQueue<Student> studentQueue  = new GenQueue<>();
        FileReader fileReader = null;

        try{
            fileReader = new FileReader("students.txt");



        }catch(FileNotFoundException e){
            System.out.println("file not found");
            return;
        }
        Scanner scanner   = new Scanner(fileReader);
        while(scanner.hasNextLine()){
            String firstName  = scanner.nextLine().trim();
            String lastName  = scanner.nextLine().trim();
            String major  = scanner.nextLine().trim();


            Student student  = new Student(firstName,lastName,major);
            studentQueue.enqueue(student);
        }
        scanner.close();
        System.out.println("Dequeueing Students");

        while(!studentQueue.empty()){
            System.out.println(studentQueue.dequeue());

        }

    }




}