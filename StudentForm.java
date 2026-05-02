import java.awt.*;
import java.awt.event.*;

public class StudentForm extends Frame implements ActionListener {

    Label lID, lName;
    TextField tID, tName;
    Checkbox male, female;
    CheckboxGroup gender;
    Button submit;

    StudentForm(){

        setLayout(new FlowLayout());

        lID = new Label("ID:");
        tID = new TextField(15);

        lName = new Label("Name:");
        tName = new TextField(15);

        gender = new CheckboxGroup();
        male = new Checkbox("Male", gender, false);
        female = new Checkbox("Female", gender, false);

        submit = new Button("Submit");

        add(lID);
        add(tID);

        add(lName);
        add(tName);

        add(male);
        add(female);

        add(submit);

        submit.addActionListener(this);

        setSize(300,200);
        setTitle("Student Form");
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e){

        String id = tID.getText();
        String name = tName.getText();
        String g = gender.getSelectedCheckbox().getLabel();

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + g);
    }

    public static void main(String[] args){
        new StudentForm();
    }
}
