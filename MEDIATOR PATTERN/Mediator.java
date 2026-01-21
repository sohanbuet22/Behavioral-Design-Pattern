public interface Mediator {
    void notify(Component sender,String event);
}

class AuthenticationDialog implements Mediator{

    private Button loginButton;
    private Button cancelButton;
    private TextBox username;
    private TextBox password;

    public AuthenticationDialog(){
        loginButton = new Button(this,"Login");
        cancelButton = new Button(this , "Cancel");
        username = new TextBox(this, "Username");
        password = new TextBox(this, "Password");
    }


    public void notify(Component sender, String event){
        if(sender == loginButton && event.equals("click")){
            handleLogin();
        }
        else if (sender == cancelButton && event.equals("click")){
            handleCancel();
        }
        else if(event.equals("textChanged")){
            System.out.println("Input field updated");
        }
    }

    private void handleLogin() {
        if (username.getText().isEmpty() || password.getText().isEmpty()) {
            System.out.println("❌ Login failed: Username or password empty");
        } else {
            System.out.println("✅ Login successful!");
        }
    }

    private void handleCancel() {
        username.setText("");
        password.setText("");
        System.out.println("Login cancelled");
    }


    public Button getLoginButton() {
        return loginButton;
    }


    public Button getCancelButton() {
        return cancelButton;
    }


    public TextBox getUsername() {
        return username;
    }


    public TextBox getPassword() {
        return password;
    }

}
