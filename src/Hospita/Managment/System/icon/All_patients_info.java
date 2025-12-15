package Hospita.Managment.System.icon;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class All_patients_info extends JFrame {

    All_patients_info(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,1050,590);
        panel.setLayout(null);
        panel.setBackground(new Color(255,197,130));
        add(panel);

        JTable table = new JTable();
        table.setBounds(5,50,1025,250);
        table.setBackground(new Color(255,197,130));
        table.setFont(new Font("Bahnschrift",Font.PLAIN,13));
        panel.add(table);
         try{
             connection c = new connection();
             String q = "SELECT * FROM patient_info";
             ResultSet resultSet = c.statement.executeQuery(q);
             table.setModel(DbUtils.resultSetToTableModel(resultSet));

         } catch (Exception e) {
             e.printStackTrace();
         }

         JLabel label = new JLabel("ID PROOF");
         label.setBounds(20,24,100,20);
         label.setFont(new Font("Bahnschrift",Font.BOLD,15));
         panel.add(label);

        JLabel label1 = new JLabel("PATIENT NAME");
        label1.setBounds(124,24,145,20);
        label1.setFont(new Font("Bahnschrift",Font.BOLD,15));
         panel.add(label1);

        JLabel label2 = new JLabel("GENDER");
        label2.setBounds(250,24,145,20);
        label2.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label2);

        JLabel label3 = new JLabel("MOBILE_NO");
        label3.setBounds(360,24,145,20);
        label3.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label3);

        JLabel label4 = new JLabel("VILLAGE");
        label4.setBounds(469,24,145,20);
        label4.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label4);

        JLabel label5 = new JLabel("DISEASE");
        label5.setBounds(585,24,145,20);
        label5.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label5);

        JLabel label6 = new JLabel("FEE PAID");
        label6.setBounds(700,24,145,20);
        label6.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label6);

        JLabel label7 = new JLabel("ROOM NO");
        label7.setBounds(820,24,145,20);
        label7.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label7);

        JLabel label8 = new JLabel("DATE & TIME");
        label8.setBounds(925,24,145,20);
        label8.setFont(new Font("Bahnschrift",Font.BOLD,15));
        panel.add(label8);

        JButton btn = new JButton("CLOSE");
        btn.setBounds(435,510,100,30);
        btn.setBackground(new Color(148,21,21));
        btn.setForeground(Color.white);
        btn.setFont(new Font("Arial",Font.BOLD,18));
        panel.add(btn);
        btn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(1060,600);
        setLayout(null);
        setLocation(270,230);
        setVisible(true);

    }

    public static void main(String[] args) {
        new All_patients_info();

    }
}
