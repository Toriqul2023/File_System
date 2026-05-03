package Controller;

import Model.Student;
import View.StudentView;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.Scanner;

public class StudentController {
    private Student student;
    private StudentView view;

    public StudentController(Student student,StudentView view){
        this.student=student;
        this.view=view;
    }
    public void createData(){
        try{
            File obj=new File("Student.txt");
            obj.createNewFile();


        }
        catch(Exception e){
            System.out.println(e);
        }
    }
    private boolean isDataexist() {
        int flag=0;
        File obj = new File("Student.txt");
        try (Scanner myReader = new Scanner(obj)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                String current = student.getName() + ","
                        + student.getPhone() + ","
                        + student.getId();
                    if(line.equals(current)){
                        flag=1;
                        break;
                    }

            }
        }
        catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        if(flag==1) return true;
        else return false;
    }
    public void writeData(){
        if (isDataexist()) System.out.println("Duplicate Data can not be saved");
        else{

            try{
                FileWriter writer=new FileWriter("Student.txt",true);
                writer.write(student.getName()+"," + student.getPhone() +"," + student.getId()+"\n");
                writer.close();

            }
            catch(Exception e){
                System.out.println(e);
            }
        }
    }
    public void readData(){
        File obj=new File("Student.txt");
        try (Scanner myReader = new Scanner(obj)) {
            while (myReader.hasNextLine()) {
                String line = myReader.nextLine();
                String[] data=line.split(",");
                System.out.println(data[0]);
            }
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }


    public void updateDetails(){
        view.printInfo();
    }


}
