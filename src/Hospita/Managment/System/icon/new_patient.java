package Hospita.Managment.System.icon;

import javax.swing.*;
import javax.swing.plaf.ColorUIResource;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class new_patient extends JFrame implements ActionListener {
    JComboBox combobox;
    JTextField textFieldNumber,textFieldName,textFieldVillage,textFieldDeposite,textFieldDisease;
    JRadioButton r1,r2;
    Choice c1;
    JLabel date;
    JButton b1 , b2;


    new_patient(){

        JPanel panel = new JPanel();
        panel.setBounds(5,5,839,690);
        panel.setLayout(null);
        panel.setBackground(new Color(255,197,130));
        add(panel);

        JLabel labelName = new JLabel("NEW PATIENTS FORM");
        labelName.setBounds(250,0,300,60);
        labelName.setFont(new Font("Arial",Font.BOLD,24));
        panel.add(labelName);

        JLabel labelID = new JLabel("ID:");
        labelID.setBounds(40,80,150,40);
        labelID.setFont(new Font("Arial",Font.BOLD,20));
        panel.add(labelID);

        combobox = new JComboBox(new String[] {"Adhaar","PAN","Driving License","Voter Id"});
        combobox.setBounds(270,82,200,30);
        combobox.setBackground(new Color(148,21,21));
        combobox.setForeground(new Color(252,255,255));
        combobox.setFont(new Font("Aptos",Font.PLAIN,20));
        panel.add(combobox);

        JLabel label1= new JLabel("Name of Patient:");
        label1.setBounds(40,140,200,30);
        label1.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(label1);

        textFieldName = new JTextField();
        textFieldName.setBounds(270,140,200,30);
        textFieldName.setBackground(new Color(148,21,21));
        textFieldName.setForeground(new Color(252,255,255));
        textFieldName.setFont(new Font("Aptos",Font.PLAIN,20));
        panel.add(textFieldName);

        JLabel labelGender = new JLabel("Gender:");
        labelGender.setBounds(40,190,200,30);
        labelGender.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelGender);

        r1 = new JRadioButton("Male");
        r1.setBounds(270,197,85,22);
        r1.setBackground(new Color(255,197,130));
        r1.setFont(new Font("Aptos",Font.PLAIN,18));
        panel.add(r1);

        r2 = new JRadioButton("Female");
        r2.setBounds(353,197,85,22);
        r2.setBackground(new Color(255,197,130));
        r2.setFont(new Font("Aptos",Font.PLAIN,18));
        panel.add(r2);


        JLabel labelNumber = new JLabel("Mobile Number:");
        labelNumber.setBounds(40,245,200,30);
        labelNumber.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelNumber);

        textFieldNumber = new JTextField();
        textFieldNumber.setBounds(270,245,200,30);
        textFieldNumber.setBackground(new Color(148,21,21));
        textFieldNumber.setForeground(new Color(252,255,255));
        textFieldNumber.setFont(new Font("Aptos",Font.PLAIN,20));
        panel.add(textFieldNumber);

        JLabel labelVillage = new JLabel("Patient's Village:");
        labelVillage.setBounds(40,305,200,30);
        labelVillage.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelVillage);

        textFieldVillage = new JTextField();
        textFieldVillage.setBounds(270,305,200,30);
        textFieldVillage.setBackground(new Color(148,21,21));
        textFieldVillage.setForeground(new Color(252,255,255));
        textFieldVillage.setFont(new Font("Aptos",Font.PLAIN,20));
        panel.add(textFieldVillage);

        JLabel labelDisease = new JLabel("Disease:");
        labelDisease.setBounds(40,365,200,30);
        labelDisease.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelDisease);

        textFieldDisease = new JTextField();
        textFieldDisease.setBounds(270,365,200,30);
        textFieldDisease.setBackground(new Color(148,21,21));
        textFieldDisease.setForeground(new Color(252,255,255));
        textFieldDisease.setFont(new Font("Aptos",Font.PLAIN,20));
        panel.add(textFieldDisease);

        JLabel labelDeposit = new JLabel("Payable Fee:");
        labelDeposit.setBounds(40,425,200,30);
        labelDeposit.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelDeposit);

        textFieldDeposite = new JTextField();
        textFieldDeposite.setBounds(270,425,200,30);
        textFieldDeposite.setBackground(new Color(148,21,21));
        textFieldDeposite.setForeground(new Color(252,255,255));
        textFieldDeposite.setFont(new Font("Aptos",Font.PLAIN,20));
        panel.add(textFieldDeposite);

        JLabel labelRoom = new JLabel("Alloted Room:");
        labelRoom.setBounds(40,485,200,30);
        labelRoom.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelRoom);

        c1 = new Choice();
        try {
            connection c = new connection();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM room");
            while (resultSet.next()) {
                c1.add(resultSet.getString("Room_NO"));
            }
        }catch(Exception e){
                e.printStackTrace();

            }

        c1.setBounds(270,485,200,40);
        c1.setFont(new Font("Aptos",Font.PLAIN,20));
        c1.setBackground(new Color(148,21,21));
        c1.setForeground(new Color(252,255,255));
        panel.add(c1);

        JLabel labelTime = new JLabel("Date & Time:");
        labelTime.setBounds(40,545,200,30);
        labelTime.setFont(new Font("Aptos",Font.BOLD,20));
        panel.add(labelTime);

        Date date1 = new Date();

        date = new JLabel(""+date1);
        date.setBounds(270,545,270,30);
        date.setFont(new Font("Aptos",Font.BOLD,18));
        panel.add(date);

        b1 = new JButton("ADD DETAILS");
        b1.setBounds(220,600,175,35);
        b1.setBackground(new Color(148,21,21));
        b1.setForeground(new Color(252,255,255));
        b1.addActionListener(this);
        panel.add(b1);

        b2 = new JButton("CANCEL");
        b2.setBounds(420,600,175,35);
        b2.setBackground(new Color(148,21,21));
        b2.setForeground(new Color(252,255,255));
        b2.addActionListener(this);
        panel.add(b2);


        setUndecorated(true);
        setSize(850,700);
        setLayout(null);
        setLocation(380,205);
        setVisible(true);


    }
    public static void main(String[] args){
        new new_patient();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource() == b1){
            connection c = new connection();
            String radiobtn = null;
            if(r1.isSelected()){
                radiobtn = "Male";
            }else if(r2.isSelected()){
                radiobtn = "female";
            }
            String s1 = (String)combobox.getSelectedItem();
            String s2 = (String)textFieldName.getText();
            String s3 = radiobtn;
            String s4 = (String)textFieldNumber.getText();
            String s5 = (String)textFieldVillage.getText();
            String s6 = (String)textFieldDisease.getText();
            String s7 = (String)textFieldDeposite.getText();
            String s8 = c1.getSelectedItem();
            String s9 = date.getText();

            try{
                String q = "INSERT INTO patient_info VALUES ('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"','"+s9+"')";
                String q1 = "UPDATE room SET Availability_Status = 'Occupied' WHERE Room_NO = "+s8;
                c.statement.executeUpdate(q);
                c.statement.executeUpdate(q1);
                JOptionPane.showMessageDialog(null,"Added Successfully");
                setVisible(false);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }else{
            setVisible(false);
        }
    }
}
