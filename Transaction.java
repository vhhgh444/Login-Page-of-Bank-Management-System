package bank.management.system;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Transaction extends JFrame implements ActionListener {

    JButton deposit,withdrawl,ministatement,pinchange,fastcash,balanceE,exit;
    String pinnumber;

    Transaction(String pinnumber){
        this.pinnumber=pinnumber;

        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("auj4.jpg"));
        Image i2=i1.getImage().getScaledInstance(900,900, Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,900,1000);
        add(image);

        JLabel text=new JLabel("Please Select Your Transaction");
        text.setBounds(330,260,700,35);
        text.setForeground(Color.white);
        text.setFont(new Font("System",Font.BOLD,16));
        image.add(text);

        deposit=new JButton("Deposit");
        deposit.setBounds(230,380,150,30);
        deposit.addActionListener(this);
        image.add(deposit);

        withdrawl=new JButton("Cash Withdrawl");
        withdrawl.setBounds(500,380,150,30);
        withdrawl.addActionListener(this);
        image.add(withdrawl);

        fastcash=new JButton("Fast Cash");
        fastcash.setBounds(230,420,150,30);
        fastcash.addActionListener(this);
        image.add(fastcash);

        ministatement=new JButton("Mini Statement");
        ministatement.setBounds(500,420,150,30);
        ministatement.addActionListener(this);
        image.add(ministatement);

        pinchange=new JButton("Pin Change");
        pinchange.setBounds(230,460,150,30);
        pinchange.addActionListener(this);
        image.add(pinchange);

        balanceE=new JButton("Balance Enquiry");
        balanceE.setBounds(500,460,150,30);
        balanceE.addActionListener(this);
        image.add(balanceE);

        exit=new JButton("Exit");
        exit.setBounds(500,500,150,30);
        exit.addActionListener(this);
        image.add(exit);



        setSize(900,900);
        setLocation(300,0);
        setUndecorated(true);
        setVisible(true);

    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==exit){
            System.exit(0);
        } else if (ae.getSource()==deposit) {
            setVisible(false);
            new bank.management.system.Deposit(pinnumber).setVisible(true);
        } else if (ae.getSource()==withdrawl) {
            setVisible(false);
            new bank.management.system.Withdrawl(pinnumber).setVisible(true);
        } else if (ae.getSource()==fastcash) {
            setVisible(false);
            new bank.management.system.FastCash(pinnumber).setVisible(true);
        } else if (ae.getSource()==pinchange) {
            setVisible(false);
            new bank.management.system.PinChange(pinnumber).setVisible(true);
        } else if (ae.getSource()==balanceE) {
            new bank.management.system.BalanceEnquery(pinnumber).setVisible(true);
        } else if (ae.getSource()==ministatement) {
           new bank.management.system.MiniStatement(pinnumber).setVisible(true);
        }
    }


    public static void main(String[] args) {
        new Transaction("");

    }
}
