package employee.management.system;

import java.awt.Choice;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

import net.proteanit.sql.DbUtils;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JOptionPane;

public class View_Employee extends JFrame implements ActionListener {
    JTable table;
    Choice choiceEmp;
    JButton searchbtn, print, update, back;

    View_Employee() {
        setTitle("View Employees");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(new Color(255, 131, 122));
        JLabel search = new JLabel("Search by employee Id");
        search.setBounds(20, 20, 150, 20);
        add(search);
        choiceEmp = new Choice();
        choiceEmp.setBounds(180, 20, 150, 20);
        add(choiceEmp);

        try {
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("Select * from employee");
            while (resultSet.next()) {
                choiceEmp.add(resultSet.getString("empID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        table = new JTable();
        try {
            Conn c = new Conn();
            ResultSet resultSet = c.statement.executeQuery("Select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jp = new JScrollPane(table);
        jp.setBounds(0, 100, 900, 600);

        searchbtn = new JButton("Search");
        searchbtn.setBounds(20, 70, 80, 20);
        searchbtn.addActionListener(this);
        add(searchbtn);

        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);

        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(320, 70, 80, 20);
        back.addActionListener(this);
        add(back);

        setSize(900, 700);
        setLayout(null);
        setLocation(300, 100);
        setVisible(true);
        add(jp);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchbtn) {
            String query = "select * from employee where empId=?";
            try {
                Conn c = new Conn();
                java.sql.PreparedStatement prepared = c.connection.prepareStatement(query);
                prepared.setString(1, choiceEmp.getSelectedItem());
                ResultSet resultSet = prepared.executeQuery();
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
                prepared.close();
                c.close();
            } catch (Exception E) {
                JOptionPane.showMessageDialog(this, "Unable to search employees: " + E.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        else if(e.getSource()==print){
            try {
                table.print();
            } catch (Exception E) {
                E.printStackTrace();
            }
        }else if(e.getSource()==update){
            if (choiceEmp.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "No employee is available to update.");
                return;
            }
            setVisible(false);
            new UpdateEmployee(choiceEmp.getSelectedItem());

        }else{
            setVisible(false);
            new Main_class();
        }

    }

    public static void main(String[] args) {
        new View_Employee();
    }
}
