package Hospita.Managment.System.icon;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class patient_discharge extends JFrame {
    patient_discharge() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 790, 480);
        panel.setBackground(new Color(255, 197, 130));
        panel.setLayout(null);
        add(panel);

        JLabel label = new JLabel("CHECK-OUT");
        label.setBounds(100, 20, 150, 20);
        label.setFont(new Font("Tahoma", Font.BOLD, 20));
        label.setForeground(Color.black);
        panel.add(label);

        JLabel label2 = new JLabel("Customer Name:");
        label2.setBounds(30, 80, 150, 20);
        label2.setFont(new Font("Tahoma", Font.BOLD, 15));
        label2.setForeground(Color.black);
        panel.add(label2);

        Choice choice = new Choice();
        choice.setBounds(200, 81, 150, 30);
        choice.setBackground(new Color(255,197,130));
        panel.add(choice);
        try {
            connection c = new connection();
            String q = "select * from patient_info";
            ResultSet resultSet = c.statement.executeQuery(q);
            while (resultSet.next()) {
                choice.add(resultSet.getString("name"));
            }
            }catch(Exception e){
                e.printStackTrace();
            }

        JLabel label3 = new JLabel("Room Number:");
        label3.setBounds(30,125,125,20);
        label3.setFont(new Font("Tahoma",Font.BOLD,15));
        label3.setForeground(Color.BLACK);
        panel.add(label3);

        JLabel Rno = new JLabel("");
        Rno.setBounds(200,125,125,20);
        Rno.setFont(new Font("Tahoma",Font.BOLD,15));
        Rno.setForeground(Color.BLACK);
        panel.add(Rno);

        JLabel label4 = new JLabel("IN Time:");
        label4.setBounds(30,170,125,20);
        label4.setFont(new Font("Tahoma",Font.BOLD,15));
        label4.setForeground(Color.BLACK);
        panel.add(label4);

        JLabel InTime = new JLabel("");
        InTime.setBounds(200,170,265,19);
        InTime.setFont(new Font("Tahoma",Font.BOLD,15));
        InTime.setForeground(Color.BLACK);
        panel.add(InTime);

        JLabel label5 = new JLabel("OUT Time:");
        label5.setBounds(30,215,125,20);
        label5.setFont(new Font("Tahoma",Font.BOLD,15));
        label5.setForeground(Color.BLACK);
        panel.add(label5);

        Date date = new Date();

        JLabel OutTime = new JLabel(""+date);
        OutTime.setBounds(200,217,265,19);
        OutTime.setFont(new Font("Tahoma",Font.BOLD,15));
        OutTime.setForeground(Color.BLACK);
        panel.add(OutTime);

        JButton discharge = new JButton("Discharge");
        discharge.setBounds(28,280,125,30);
        discharge.setBackground(new Color(148,21,21));
        discharge.setForeground(Color.white);
        discharge.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(discharge);
        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    connection c = new connection();
                    c.statement.executeUpdate("delete from patient_info where name='"+choice.getSelectedItem()+"'");
                    c.statement.executeUpdate("update room set Availability_Status = 'Available' where Room_NO='"+Rno.getText()+"'");
                    JOptionPane.showMessageDialog(null,"Patient "+choice.getSelectedItem()+" Discharged");
                    setVisible(false);
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JButton check = new JButton("Check");
        check.setBounds(174,280,125,30);
        check.setBackground(new Color(148,21,21));
        check.setForeground(Color.white);
        check.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(check);
        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    connection c = new connection();
                    ResultSet resultSet = c.statement.executeQuery("select * from patient_info where name ='"+choice.getSelectedItem()+"'");
                    while(resultSet.next()){
                        Rno.setText(resultSet.getString("room_number"));
                        InTime.setText(resultSet.getString("Time"));
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });


        JButton back = new JButton("Back");
        back.setBounds(324,280,125,30);
        back.setBackground(new Color(148,21,21));
        back.setForeground(Color.white);
        back.setFont(new Font("Tahoma",Font.BOLD,14));
        panel.add(back);
        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);

            }
        });

        setUndecorated(true);
        setSize(800, 500);
        setLayout(null);
        setLocation(350, 230);
        setVisible(true);
    }

        public static void main (String[]args){
            new patient_discharge();


        }
    }
