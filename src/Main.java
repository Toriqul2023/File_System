import Controller.StudentController;
import Model.Student;
import View.StudentView;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student s=new Student("Jaber Haiyam islam","800",406);
        StudentView view=new StudentView(s);

        StudentController controller=new StudentController(s,view);

        controller.createData();
        controller.writeData();
        controller.readData();
    }
}