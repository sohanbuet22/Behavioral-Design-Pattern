import org.xml.sax.HandlerBase;

public class GumbleMachine {
    State soldOutState;
    State noQuarterState;
    State hasQuarterState;
    State soldState;
    State winnerState;

    State state = soldOutState;
    int count = 0;

    public GumbleMachine(int numberGumballs){
        this.count = numberGumballs;
        noQuarterState = new NoQuarterState(this);
        hasQuarterState = new hasQuarterState(this);
        soldState = new SoldState(this);
        soldOutState = new SoldOutState(this);

        if(numberGumballs > 0){
            state = noQuarterState;
        }
    }


     public void insertQuarter(){
        state.insertQuarter();  
    }
    public void ejectQuarter(){
        state.ejectQuarter();  
    }

    public void turnCrank(){
        state.turnCrank();
        state.dispense();  
    }

     public void releaseBall(){
        System.out.println("A gumball comes rolling out the slot...");
        if(count!=0){
            count = count -1;
        }
    }  
 

    public void setState(State state) {
        this.state = state;
    }

    public int getCount() {
        return count;
    }



    public State getNoQuarterState() {
        return noQuarterState;
    }

    public State getHasQuarterState() {
        return hasQuarterState;
    }

    public State getSoldState() {
        return soldState;
    }

    public State getSoldOutState() {
        return soldOutState;
    }  

    public State getWinnerState(){
        return winnerState;
    }
    
}
