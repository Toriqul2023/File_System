package View;

import Model.Student;

import javax.swing.*;
import java.io.File;

public class StudentView extends JFrame {
    private Student s;
    public StudentView(Student s){
        this.s=s;
    }
    public void printInfo(){
        System.out.println("S name " + s.getName());
        System.out.println(" S phone "+s.getPhone());
        System.out.println("S id " +s.getId());
    }


}
