package employee.management.system;

import java.awt.Choice;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import javax.swing.Action;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class RemoveEmployee extends JFrame implements ActionListener {

    Choice choiceEMPID;
    JButton delete, back;
    RemoveEmployee() {
        setTitle("Remove Employee");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel label = new JLabel("Employee ID");
        label.setBounds(50, 50, 100, 30);
        label.setFont(new Font("Tahoma", Font.BOLD, 15));
        add(label);

        choiceEMPID=new Choice();
        choiceEMPID.setBounds(200,50,150,30);
        add(choiceEMPID);

        try {
            Conn c= new Conn();
            ResultSet resultSet=c.statement.executeQuery("select * from employee");
            while(resultSet.next()){
                choiceEMPID.add(resultSet.getString("empId"));
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }


        JLabel labelName=new JLabel("Name");
        labelName.setBounds(50,100,100,30);
        labelName.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelName);

        JLabel textName=new JLabel();
        textName.setBounds(200,100,100,30);
        add(textName);

        JLabel labelphone=new JLabel("Phone");
        labelphone.setBounds(50,150,100,30);
        labelphone.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelphone);

        JLabel textPhone=new JLabel();
        textPhone.setBounds(200,150,100,30);
        add(textPhone);

        JLabel labelemail=new JLabel("Email");
        labelemail.setBounds(50,200,100,30);
        labelemail.setFont(new Font("Tahoma",Font.BOLD,15));
        add(labelemail);

        JLabel textEmail=new JLabel();
        textEmail.setBounds(200,200,100,30);
        add(textEmail);

        try {
            Conn c=new Conn();
            if (choiceEMPID.getSelectedItem() != null) {
                PreparedStatement prepared=c.connection.prepareStatement("select * from employee where empId=?");
                prepared.setString(1, choiceEMPID.getSelectedItem());
                ResultSet resultSet=prepared.executeQuery();
                while(resultSet.next()){
                    textName.setText(resultSet.getString("name"));
                    textPhone.setText(resultSet.getString("phone"));
                    textEmail.setText(resultSet.getString("email"));
                }
                prepared.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        choiceEMPID.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent E){
                try {
                    Conn c=new Conn();
                    PreparedStatement prepared=c.connection.prepareStatement("select * from employee where empId=?");
                    prepared.setString(1, choiceEMPID.getSelectedItem());
                    ResultSet resultSet=prepared.executeQuery();
                    while(resultSet.next()){
                        textName.setText(resultSet.getString("name"));
                        textPhone.setText(resultSet.getString("phone"));
                        textEmail.setText(resultSet.getString("email"));
                    }
                    prepared.close();
                    c.close();

                } catch (Exception ex) {
                    ex.printStackTrace();
                }
                
            }
        });

        delete=new JButton("Delete");
        delete.setBounds(80,300,100,30);
        delete.setBackground(Color.black);
        delete.setForeground(Color.white);
        delete.addActionListener(this);
        add(delete);

        back=new JButton("Back");
        back.setBounds(220,300,100,30);
        back.setBackground(Color.black);
        back.setBackground(Color.white);
        back.addActionListener(this);
        add(back);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/delete.png"));
        Image i2=i1.getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel img=new JLabel(i3);
        img.setBounds(700,80,200,200);
        add(img);

        ImageIcon i11=new ImageIcon(ClassLoader.getSystemResource("icons/rback.png"));
        Image i22=i11.getImage().getScaledInstance(1120, 630, Image.SCALE_DEFAULT);
        ImageIcon i33=new ImageIcon(i22);
        JLabel image =new JLabel(i33);
        image.setBounds(0,0,1120,630);
        add(image);
    

        setSize(1000, 400);
        setLocation(300, 150);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed( ActionEvent e){
        if(e.getSource()==delete){
            String empId = choiceEMPID.getSelectedItem();
            if (empId == null) {
                JOptionPane.showMessageDialog(this, "No employee is available to delete.");
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this,
                "Delete employee " + empId + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) return;
            try {
                Conn c=new Conn();
                PreparedStatement prepared=c.connection.prepareStatement("delete from employee where empId=?");
                prepared.setString(1, empId);
                prepared.executeUpdate();
                prepared.close();
                c.close();
                JOptionPane.showMessageDialog(null, "Employee Deleted Successfully!");
                setVisible(false);
                new Main_class();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Unable to delete employee: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else{
            setVisible(false);
            new Main_class();
        }
    }

    public static void main(String[] args) {
        new RemoveEmployee();

    }

}
