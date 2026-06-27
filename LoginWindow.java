import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;

class LoginWindow extends Frame implements ActionListener{
    Label usrLabel, pwdLabel;
    TextField usrText, pwdText;
    Button loginButton, backButton, clearButton;

    public LoginWindow(){
        setTitle("Login Window");
        setSize(400, 400);
        setLayout(null);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        usrLabel=new Label("User Name: ");
        pwdLabel=new Label("Password: ");

        usrText=new TextField();
        pwdText=new TextField();
        pwdText.setEchoChar('*');

        loginButton=new Button("Login");
        backButton=new Button("Back");
        clearButton=new Button("Clear");

        usrLabel.setBounds(50, 80, 100, 30);
        usrText.setBounds(160, 80, 150, 30);   
        pwdLabel.setBounds(50, 130, 100, 30);
        pwdText.setBounds(160, 130, 150, 30);

        loginButton.setBounds(50, 200, 80, 40);
        clearButton.setBounds(150, 200, 80, 40);
        backButton.setBounds(250, 200, 80, 40);

        add(usrLabel);
        add(usrText);
        add(pwdLabel);
        add(pwdText);
        add(loginButton);
        add(clearButton);
        add(backButton);

        loginButton.addActionListener(this);
        clearButton.addActionListener(this);
        backButton.addActionListener(this);
        
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==loginButton){
            String user=usrText.getText();
            String pass=pwdText.getText();

            try{
                BufferedReader br=new BufferedReader(new FileReader("UserLogin.txt"));
                String line;
                boolean loginSuccess=false;
                while((line=br.readLine())!=null){
                    String[] data=line.split(",");
                    if(data[0].equals(user) && data[1].equals(pass)){
                        loginSuccess=true;
                        break;
                    }
                }
                br.close();
                if(loginSuccess){
                    new WelcomeWindow(user);
                    this.dispose();
                }
                else{
                    showMessage("Invalid Username or Password.");
                }
            }
            catch(Exception e){
                showMessage("Error: " + e.getMessage());
            }

        }
        else if(ae.getSource()==clearButton){
            usrText.setText("");
            pwdText.setText("");
        }
        else if(ae.getSource()==backButton){
            new LoginAuthentication();
            this.dispose();
        }
    }

    void showMessage(String text){
        Dialog d=new Dialog(this, "Message", false);
        d.setLayout(new FlowLayout());
        d.add(new Label(text));
        d.setSize(250,100);
        d.setLocation(100,100);
        d.setVisible(true);
        d.addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent we) {
            d.dispose();}
        });
    }
}
