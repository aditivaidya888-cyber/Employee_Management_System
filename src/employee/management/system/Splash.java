package employee.management.system;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class Splash extends JFrame{
     Splash(){
       setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       setTitle("Employee Management System");
       ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/front.gif"));
       Image i2=i1.getImage().getScaledInstance(1170,650,Image.SCALE_DEFAULT);
       ImageIcon i3=new ImageIcon(i2);
       JLabel image=new JLabel(i3);
       image.setBounds(0,0,1170,650);
       add(image);


        setSize(1170,650);
        setLocation(200,50);
        setLayout(null);
        setVisible(true);

       
        Timer timer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent event) {
            setVisible(false);
            new Login();
            }
        });
        timer.setRepeats(false);
        timer.start();

     }
    public static void main(String[] args) {
       SwingUtilities.invokeLater(Splash::new);
    }
}