package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PinChange extends JFrame implements ActionListener {

    JPasswordField pin,repin;
    JButton change, back;
    String pinnumber;

    PinChange(String pinnumber){
        this.pinnumber=pinnumber;

        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("auj4.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);


        JLabel text=new JLabel("CHANGE YOUR PIN");
        text.setForeground(Color.white);
        text.setFont(new Font("System",Font.BOLD,16));
        text.setBounds(380,200,500,35);
       image. add(text);

        JLabel pintext=new JLabel("New PIN: ");
        pintext.setForeground(Color.white);
        pintext.setFont(new Font("System",Font.BOLD,16));
        pintext.setBounds(240,320,180,25);
        image. add(pintext);

        pin=new JPasswordField();
        pin.setFont(new Font("Raleway",Font.BOLD,25));
        pin.setBounds(400,320,180,25);
        image.add(pin);

        JLabel repintext=new JLabel("Re-Enter New PIN: ");
        repintext.setForeground(Color.white);
        repintext.setFont(new Font("System",Font.BOLD,16));
        repintext.setBounds(240,360,180,25);
        image. add(repintext);

        repin=new JPasswordField();
        repin.setFont(new Font("Raleway",Font.BOLD,25));
        repin.setBounds(400,360,180,25);
        image.add(repin);

        change=new JButton("Change");
        change.setBounds(500,420,150,30);
        change.addActionListener(this);
        image.add(change);

        back=new JButton("Back");
        back.setBounds(500,455,150,30);
        back.addActionListener(this);
        image.add(back);


        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae){
        if (ae.getSource()==change){
        try{
            String npin=pin.getText();
            String rpin=repin.getText();


            if(npin.equals(rpin)){
                JOptionPane.showMessageDialog(null,"Entered PIN doesn't match");
                return;
            }
            if (npin.equals("")){
                JOptionPane.showMessageDialog(null,"Please enter new PIN");
                return;
            }
            if (rpin.equals("")){
                JOptionPane.showMessageDialog(null,"Please reenter new PIN");
                return;
            }
            bank.management.system.Conn conn=new bank.management.system.Conn();
            String query1="update bank set pin = '"+rpin+"' where pin = '"+pinnumber+"'";
            String query2="update login set pin = '"+rpin+"' where pin = '"+pinnumber+"'";
            String query3="update signupthree set pin = '"+rpin+"' where pin = '"+pinnumber+"'";

            conn.s.executeUpdate(query1);
            conn.s.executeUpdate(query2);
            conn.s.executeUpdate(query3);

            JOptionPane.showMessageDialog(null,"PIN changed successfully");

            setVisible(false);
            new bank.management.system.Transaction(rpin).setVisible(true);

        }
        catch (Exception e){
            System.out.println(e);
        }
        }
        else {
            setVisible(false);
            new bank.management.system.Transaction(pinnumber).setVisible(true);
        }

    }

    public static void main(String[] args) {
        new PinChange("").setVisible(true);

    }
}
