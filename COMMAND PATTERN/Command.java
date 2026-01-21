public interface Command {
    void execute();
}

class CopyCommand implements Command{
    private Editor receiver;

    public CopyCommand(Editor receiver){
        this.receiver = receiver;
    }

    public void execute(){
        receiver.copy();
    }
}

class PasteCommand implements Command{
    private Editor receiver;

    public PasteCommand(Editor receiver){
        this.receiver = receiver;
    }

    public void execute(){
        receiver.paste();
    }
}
