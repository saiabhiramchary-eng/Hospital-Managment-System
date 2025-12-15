package Hospita.Managment.System.icon;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {

    JTable table;

    Room(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,640,390);
        panel.setLayout(null);
        panel.setBackground(new Color(255,197,130));
        add(panel);

        table = new JTable();
        table.setBounds(100,50,500,200);
        table.setBackground(new Color(255,197,130));
        table.setForeground(Color.black);
        table.setFont(new Font("Aptos",Font.PLAIN,16));
        panel.add(table);

        try{
            connection c = new connection();
            String q = "SELECT * FROM room";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel label = new JLabel("ROOM NO");
        label.setBounds(101,15,150,30);
        label.setFont(new Font("Aptos",Font.BOLD,18));
        panel.add(label);

        JLabel label1 = new JLabel("AVAILABILITY");
        label1.setBounds(229,15,145,30);
        label1.setFont(new Font("Aptos",Font.BOLD,17));
        panel.add(label1);

        JLabel label2 = new JLabel("FEE AMOUNT");
        label2.setBounds(355,15,145,30);
        label2.setFont(new Font("Aptos",Font.BOLD,17));
        panel.add(label2);

        JLabel label3 = new JLabel("ROOM TYPE");
        label3.setBounds(482,15,145,30);
        label3.setFont(new Font("Aptos",Font.BOLD,17));
        panel.add(label3);

        JButton btn1 = new JButton("BACK");
        btn1.setBounds(245,320,100,25);
        btn1.setBackground(new Color(148,21,21));
        btn1.setForeground(Color.white);
        btn1.setFont(new Font("Aptos",Font.BOLD,18));
        panel.add(btn1);
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        setUndecorated(true);
        setSize(650,400);
        setLayout(null);
        setLocation(380,302);
        setVisible(true);

    }
    public static void main(String[] args){
        new Room();

    }
}
