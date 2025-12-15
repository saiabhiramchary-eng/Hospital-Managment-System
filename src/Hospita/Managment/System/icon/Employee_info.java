package Hospita.Managment.System.icon;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    Employee_info(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,790,490);
        panel.setLayout(null);
        panel.setBackground(new Color(255,197,130));
        add(panel);

        JTable table = new JTable();
        table.setBounds(10,40,760,200);
        table.setBackground(new Color(255,197,130));
        table.setFont(new Font("Aptos",Font.BOLD,14));
        panel.add(table);
        try{
            connection c = new connection();
            String q = "SELECT * FROM emp_info";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("Name");
        label1.setBounds(41,9,70,25);
        label1.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label1);

        JLabel label2 = new JLabel("Age");
        label2.setBounds(180,9,70,25);
        label2.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label2);

        JLabel label3 = new JLabel("Salary");
        label3.setBounds(280,9,150,25);
        label3.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label3);

        JLabel label4 = new JLabel("Gmail");
        label4.setBounds(430,9,150,25);
        label4.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label4);

        JLabel label5 = new JLabel("Adhaar Number");
        label5.setBounds(522,9,150,25);
        label5.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label5);

        JLabel label6 = new JLabel("Mobile Number");
        label6.setBounds(650,9,150,25);
        label6.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(label6);

        JButton button = new JButton("BACK");
        button.setBounds(300,250,120,30);
        button.setBackground(new Color(147,21,21));
        button.setForeground(Color.white);
        panel.add(button);
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);


        setSize(800,500);
        setLayout(null);
        setLocation(350,230);
        setVisible(true);

    }
    public static void main(String[] args) {
        new Employee_info();

    }
}
