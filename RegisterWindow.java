
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;

class RegisterWindow extends Frame implements ActionListener{
    Label usrLabel, pwdLabel;
    TextField usrText, pwdText;
    Button registerButton, backButton;
    RegisterWindow(){
        setTitle("Registration Window");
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

        registerButton=new Button("Register");
        backButton=new Button("Back to Login");

        usrLabel.setBounds(50, 80, 100, 30);
        usrText.setBounds(160, 80, 150, 30);   
        pwdLabel.setBounds(50, 130, 100, 30);
        pwdText.setBounds(160, 130, 150, 30);

        registerButton.setBounds(80, 200, 100, 40);
        backButton.setBounds(200, 200, 100, 40);

        add(usrLabel);
        add(usrText);
        add(pwdLabel);
        add(pwdText);
        add(registerButton);
        add(backButton);

        registerButton.addActionListener(this);
        backButton.addActionListener(this);
        
        setVisible(true);
    }
    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==registerButton){
            String user=usrText.getText();
            String pass=pwdText.getText();

            if(user.isEmpty() || pass.isEmpty()){
                showMessage("Please fill all fields.");
            }
            else if(!user.matches("^(?=.*[a-zA-Z])(?=.*\\d).+$")){
                showMessage("Username must contain letters and digits.");
            }
            else if(pass.length()<6){
                showMessage("Password must be at least 6 characters long.");
            }
            else{
                try {
                    BufferedReader br=new BufferedReader(new FileReader("UserLogin.txt"));
                    String line;
                    boolean exists=false;

                    while((line=br.readLine())!=null){
                        String storedUser=line.split(",")[0];
                        if(storedUser.equals(user)){
                            exists=true;
                            break;
                        }
                    }
                    br.close();
                    if(exists){
                        showMessage("Username already exists. Choose another one.");
                    }
                    else{
                        FileWriter fw=new FileWriter("UserLogin.txt", true);
                        fw.write(user + "," + pass + "\n");
                        fw.close();
                        showMessage("Registration successful! You can now log in.");
                        new LoginAuthentication();
                        this.dispose();
                    }

                } catch (Exception e) {
                    showMessage("Error: " + e.getMessage());
                }
            }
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
