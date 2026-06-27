import java.awt.*;
import java.awt.event.*;

class WelcomeWindow extends Frame implements ActionListener{

    Button back;

    public WelcomeWindow(String username){
        setTitle("Welcome Window");
        setSize(400,400);
        setLayout(null);

        Label msg=new Label("Welcome, " + username + "!");
        msg.setBounds(100, 150, 200, 30);
        add(msg);

        back=new Button("Back");
        back.setBounds(200, 250, 80, 40);
        add(back);
        back.addActionListener(this);

        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == back){
            new LoginWindow();
            this.dispose();
        }
    }
        
}
