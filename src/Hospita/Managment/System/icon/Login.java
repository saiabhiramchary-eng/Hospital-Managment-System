package Hospita.Managment.System.icon;

import com.mysql.cj.protocol.Resultset;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {
    JTextField textfield;
    JPasswordField pf;
    JButton b1, b2;

    Login() {

        JLabel L1 = new JLabel("Username:");
        L1.setBounds(50, 20, 100, 30);
        L1.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(L1);

        JLabel L2 = new JLabel("Password:");
        L2.setBounds(50, 70, 100, 30);
        L2.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(L2);

        textfield = new JTextField();
        textfield.setBounds(150, 20, 150, 30);
        textfield.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(textfield);

        pf = new JPasswordField();
        pf.setBounds(150, 70, 150, 30);
        pf.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(pf);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("Hospita/icon/login.png"));
        Image image = i1.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(image);
        JLabel label = new JLabel(i2);
        label.setBounds(320,-30,400,300);
        add(label);

        b1 = new JButton("Login");
        b1.setBounds(100, 120, 70, 30);
        b1.setFont(new Font("Aptos", Font.BOLD, 12));
        b1.addActionListener(this);
        add(b1);

        b2 = new JButton("Cancel");
        b2.setBounds(180, 120, 90, 30);
        b2.setFont(new Font("Aptos", Font.BOLD, 12));
        b2.addActionListener(this);
        add(b2);


        getContentPane().setBackground(new Color(255, 197, 130));
        setSize(780, 400);
        setLocation(400, 250);
        setTitle("Login page");
        setLayout(null);
        setVisible(true);



    }
    static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            try{
                connection c = new connection();
                String user = textfield.getText();
                String pass = pf.getText();

                String q = "select * from login where username = '"+user+"' and password = '"+pass+"'";
                ResultSet resultSet = c.statement.executeQuery(q);

                if (resultSet.next()) {
                    new Reception();
                    setVisible(false);

                } else {
                    JOptionPane.showMessageDialog(null,"Invalid");
                }


            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }else{
            System.exit(1);

        }

    }
}


