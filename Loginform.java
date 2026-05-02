import java.awt.*;
import javax.swing.*;

public class Loginform {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Login");

        JTextField user = new JTextField(15);
        JPasswordField pass = new JPasswordField(15);
        JButton Login = new JButton("Login");

        Login.addActionListener(e -> {
            if(user.getText().equals("admin") &&
                new String(pass.getPassword()).equals("123")) {
                    JOptionPane.showMessageDialog(frame, "Login success");
            } else {
                JOptionPane.showMessageDialog(frame, "Login Failed");
        }
    
        });

        frame.setLayout(new FlowLayout());

        frame.add(new JLabel("Username:"));
        frame.add(user);
        frame.add(new JLabel("Password:"));
        frame.add(pass);
        frame.add(Login);

        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }


}