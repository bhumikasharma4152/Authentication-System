import java.awt.*;
import java.awt.event.*;
public class LoginAuthentication extends Frame implements ActionListener {
    Button loginButton,signButton;
    LoginAuthentication(){
        setTitle("Login Authentication");
        setSize(400, 400);
        setLayout(null);

        addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent we) {
            System.exit(0);}
        });

        loginButton = new Button("Login");
        signButton = new Button("Sign Up");

        loginButton.setBounds(120, 130, 150, 40);
        signButton.setBounds(120, 200, 150, 40);
        
        add(loginButton);
        add(signButton);
        
        loginButton.addActionListener(this);
        signButton.addActionListener(this);
        
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == signButton){
            new RegisterWindow();
            this.dispose();
        }
        else if(ae.getSource() == loginButton){
            new LoginWindow();
            this.dispose();
        }
    }

    public static void main(String[] args) {
        new LoginAuthentication();
    }
}