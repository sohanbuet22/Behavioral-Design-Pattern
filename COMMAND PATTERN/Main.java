public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();

        Command copy = new CopyCommand(editor);
        Command paste = new PasteCommand(editor);

        Button button = new Button();

        button.setCommand(copy);
        button.executeCommand();

        button.setCommand(paste);
        button.executeCommand();
    }
}