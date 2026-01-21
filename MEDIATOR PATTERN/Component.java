import org.w3c.dom.Text;

abstract class Component {
    protected Mediator mediator;

    public Component(Mediator mediator){
        this.mediator = mediator;
    }
}

class Button extends Component{
    private String name;

    public Button(Mediator mediator, String name){
        super(mediator);
        this.name = name;
    }

    public void click(){
        System.out.println(name + " button clicked");
        mediator.notify(this,"click");
    }

    public String getName(){
        return name;
    }
}

class TextBox extends Component{
    private String text="";
    private String name;

    public TextBox(Mediator mediator, String name){
        super(mediator);
        this.name = name;
    }

    public void setText(String text){
        this.text=text;
        System.out.println(name + " set to: "+text);
        mediator.notify(this,"textChanged");
    }

    public String getName(){
        return name;
    }

    public String getText(){
        return text;
    }
}


