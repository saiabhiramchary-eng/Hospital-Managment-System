package Hospita.Managment.System.icon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame {

    Reception(){


        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(5,150,1520,770);
        panel.setBackground(new Color(255, 197, 130));
        add(panel);

        JPanel panel2 = new JPanel();
        panel2.setLayout(null);
        panel2.setBounds(5,4,1520,140);
        panel2.setBackground(new Color(148,21,21));
        add(panel2);


        ImageIcon i3 = new ImageIcon(ClassLoader.getSystemResource("Hospita/icon/login.png"));
        Image imageic = i3.getImage().getScaledInstance(250,250,Image.SCALE_DEFAULT);
        ImageIcon i4 = new ImageIcon(imageic);
        JLabel label = new JLabel(i4);
        label.setBounds(1220,-40,250,250);
        panel2.add(label);

        JButton btn1 = new JButton("Add Patient");
        btn1.setBounds(50,15,200,30);
        btn1.setBackground(new Color(255, 197, 130));
        panel2.add(btn1);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new new_patient();
            }
        });

        JButton btn2 = new JButton("Room");
        btn2.setBounds(50,50,200,30);
        btn2.setBackground(new Color(255,197,130));
        panel2.add(btn2);
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Room();
            }
        });

        JButton btn3 = new JButton("Department");
        btn3.setBounds(50,85,200,30);
        btn3.setBackground(new Color(255,197,130));
        panel2.add(btn3);
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Department();
            }
        });

        JButton btn4 = new JButton("All Employees Info");
        btn4.setBounds(300,15,200,30);
        btn4.setBackground(new Color(255,197,130));
        panel2.add(btn4);
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Employee_info();
            }
        });

        JButton btn5 = new JButton("All Patients_info");
        btn5.setBounds(300,50,200,30);
        btn5.setBackground(new Color(255,197,130));
        panel2.add(btn5);
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new All_patients_info();
            }
        });

        JButton btn6 = new JButton("Patients Discharge");
        btn6.setBounds(300,85,200,30);
        btn6.setBackground(new Color(255,197,130));
        panel2.add(btn6);
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new patient_discharge();
            }
        });

        JButton btn7 = new JButton("Logout");
        btn7.setBounds(550,15,200,30);
        btn7.setBackground(new Color(255,197,130));
        panel2.add(btn7);
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Login();
            }
        });
        setSize(1950,1200);
        getContentPane().setBackground(Color.white);
        setLayout(null);
        setVisible(true);
    }

    static void main(String[] args){
        new Reception();
    }
}
