public class Main {
    public static void main(String[] args) {
        AuthenticationDialog dialog = new AuthenticationDialog();

        dialog.getUsername().setText("admin");
        dialog.getPassword().setText("1234");

        dialog.getLoginButton().click();

        System.out.println("-----");

        dialog.getCancelButton().click();
    }
}
