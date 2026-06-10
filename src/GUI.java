import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI implements ActionListener {


    Game game;

    JButton cookieButton;
    JButton upgrade1;
    JButton upgrade2;
    JButton upgrade3;
    JButton doubleCookies;


    JLabel cookieLabel;

    JFrame frame;
    JPanel panel1;
    JPanel panel2;
    JPanel panel3;
    JPanel panel4;

    public GUI() {

        game = new Game();

        frame = new JFrame();

        frame = new JFrame();
        panel1 = new JPanel();
        panel1.setBackground(Color.BLUE);
        panel2 = new JPanel();
        panel2.setBackground(Color.GREEN);
        panel3 = new JPanel();
        panel3.setBackground(Color.RED);
        panel4 = new JPanel();
        panel4.setBackground(Color.YELLOW);
        cookieButton = new JButton("MUCHO COOKIE");

        upgrade1 = new JButton("CURSOR");
        upgrade2 = new JButton("GRANDMA");
        upgrade3 = new JButton("FACTORY");
        doubleCookies = new JButton("2X COOKIES");
        doubleCookies.addActionListener(this);
        cookieLabel = new JLabel("Cookies: 0");


        cookieButton.addActionListener(this);

        upgrade1.addActionListener(this);
        upgrade2.addActionListener(this);
        upgrade3.addActionListener(this);
        doubleCookies.addActionListener(this);

        frame.setLayout(new GridLayout(2,2));
        frame.setSize(400,400);
        frame.add(panel1);
        frame.add(panel2);
        frame.add(panel3);
        frame.add(panel4);

        panel1.add(cookieLabel);

        panel2.add(cookieButton);

        panel3.add(upgrade1);
        panel3.add(upgrade2);

        panel4.add(upgrade3);
        panel4.add(doubleCookies);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {


    }

}

