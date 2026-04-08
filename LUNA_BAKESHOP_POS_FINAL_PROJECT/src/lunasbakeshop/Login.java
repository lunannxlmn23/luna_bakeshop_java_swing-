package lunasbakeshop;

import Panels.BackgroundPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Login extends JFrame {

    Image icon = new ImageIcon(ClassLoader.getSystemResource("Images/cash-register.png")).getImage();//window icon
    JButton loginbtn;
    JLabel titlelbl, userlbl, passlbl;
    JTextField nametxt;
    JPasswordField passtxt;

    // Example credentials
    private String correctUser = "anna";
    private String correctPass = "1111";

    public Login() {
        setTitle("Luna's Bakeshop");
        setSize(720, 470);
        setResizable(false);
        setIconImage(icon);
        setLocationRelativeTo(null); // Centered screen
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        BackgroundPanel bg = new BackgroundPanel("background.png");
        bg.setLayout(null);

        // Title label
        titlelbl = new JLabel("LOGIN");
        titlelbl.setBounds(470, 30, 250, 50);
        titlelbl.setFont(new Font("Verdana", Font.BOLD, 36));
        titlelbl.setForeground(new Color(50, 50, 50));//dark gray
        bg.add(titlelbl);

        // Username label
        userlbl = new JLabel("Username:");
        userlbl.setBounds(400, 130, 100, 25);
        userlbl.setFont(new Font("Verdana", Font.PLAIN, 18));
        userlbl.setForeground(new Color(0, 0, 0));
        bg.add(userlbl);

        // Username field
        nametxt = new JTextField();
        nametxt.setBounds(400, 160, 250, 35);
        nametxt.setFont(new Font("Verdana", Font.PLAIN, 18));
        nametxt.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
        nametxt.setForeground(Color.BLACK);
        bg.add(nametxt);


        // Password label
        passlbl = new JLabel("Password:");
        passlbl.setBounds(400, 210, 100, 25);
        passlbl.setFont(new Font("Verdana", Font.PLAIN, 18));
        passlbl.setForeground(new Color(0, 0, 0));
        bg.add(passlbl);

        // Password field
        //password text box hides characters using *
        passtxt = new JPasswordField();
        passtxt.setBounds(400, 240, 250, 35);
        passtxt.setFont(new Font("Verdana", Font.PLAIN, 18));
        passtxt.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
        passtxt.setForeground(Color.BLACK);
//        passtxt.setBorder(BorderFactory.createLineBorder(Color.green,1));
        passtxt.setEchoChar('*');
        bg.add(passtxt);


        // Show password check box
        JCheckBox showPass = new JCheckBox("Show Password");
        showPass.setBounds(400, 280, 150, 20);
        showPass.setFont(new Font("Verdana", Font.PLAIN, 14));
        showPass.setFocusPainted(false);
        showPass.setForeground(Color.BLACK); //text color
        showPass.setOpaque(false);
        bg.add(showPass);

// Check box action (toggle password visibility)
        showPass.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String current = String.valueOf(passtxt.getPassword());

                if (showPass.isSelected()) {
                    passtxt.setEchoChar((char) 0); // Show text
                } else {
                    // Only hide if it's NOT the placeholder text
                    passtxt.setEchoChar('*');
                }
            }
        });


        // LOGIN BUTTON
        loginbtn = new JButton("Login");
        loginbtn.setBounds(400, 320, 250, 45);
        loginbtn.setFont(new Font("Verdana", Font.BOLD, 18));
        loginbtn.setBackground(new Color(183, 233, 177)); //light green
        loginbtn.setForeground(Color.BLACK);//text color
        loginbtn.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
        loginbtn.setFocusPainted(false);
        bg.add(loginbtn);

        // BUTTON ACTION
        loginbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = nametxt.getText().trim();
                String password = String.valueOf(passtxt.getPassword());

                if (username.isEmpty()) {
                	nametxt.setBorder(BorderFactory.createLineBorder(Color.red,1));

                    JOptionPane.showMessageDialog(null, "Please enter username or password",
                    		"Error",
                    		JOptionPane.ERROR_MESSAGE);
                    nametxt.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
                    
                } 
                else if (password.isEmpty()) {
                	passtxt.setBorder(BorderFactory.createLineBorder(Color.red,1));
                    JOptionPane.showMessageDialog(null, "Please enter username or password",
                    		"Error",
                    		JOptionPane.ERROR_MESSAGE);
                    passtxt.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
                    
                }else if (username.equals(correctUser) && password.equals(correctPass)) {
                    dispose();//close login window
                    new LoadingScreen();//open loading screen
                } else {
                	nametxt.setBorder(BorderFactory.createLineBorder(Color.red,1));
                	passtxt.setBorder(BorderFactory.createLineBorder(Color.red,1));
                    JOptionPane.showMessageDialog(null, "Invalid username or password",
                    		 "Error",
                    		 JOptionPane.ERROR_MESSAGE);
                    nametxt.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
                    passtxt.setBorder(BorderFactory.createLineBorder(Color.GREEN,1));
                    
                    nametxt.setText("");
                    passtxt.setText("");
                    passtxt.requestFocus();
                }
            }
        });

        add(bg);//add background panel to window
        setVisible(true);
    }

    public static void main(String[] args) {
        new Login();
    }
}
