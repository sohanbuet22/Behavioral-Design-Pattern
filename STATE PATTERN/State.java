import java.util.Random;

public interface State{
    void insertQuarter();
    void ejectQuarter();
    void turnCrank();
    void dispense();
}

class NoQuarterState implements State{
    GumbleMachine gumbleMachine;

    public NoQuarterState(GumbleMachine gumbleMachine){
        this.gumbleMachine=gumbleMachine;
    }

    @Override
    public void dispense() {
        System.out.println("You need to pay first");
        
    }

    @Override
    public void ejectQuarter() {

        System.out.println("You haven't inserted a quarter");
        
    }
    @Override
    public void insertQuarter() {
        System.out.println("You inserted a quarter");
        gumbleMachine.setState(gumbleMachine.getHasQuarterState());
    }

    @Override
    public void turnCrank() {
        System.out.println("You turned ,but there's no quarter");      
    }    

}

class hasQuarterState implements State{
    Random randomwinner = new Random(System.currentTimeMillis());
    GumbleMachine gumbleMachine;

    public hasQuarterState(GumbleMachine gumbleMachine){
        this.gumbleMachine=gumbleMachine;
    }

    @Override
    public void dispense() {
        System.out.println("No gumball dispensed");
        
    }

    @Override
    public void ejectQuarter() {
        System.out.println("Quarter returned");
        gumbleMachine.setState(gumbleMachine.getNoQuarterState());
        
    }

    @Override
    public void insertQuarter() {
        System.out.println("You can't insert another quarter");
        
    }

    @Override
    public void turnCrank() {
        System.out.println("You turned...");
        int winner = randomwinner.nextInt(10);
        if((winner == 0 )&& (gumbleMachine.getCount() > 0)){
            gumbleMachine.setState(gumbleMachine.getWinnerState());
        }else{
            gumbleMachine.setState(gumbleMachine.getSoldState());
        }
        
        
    }

}


class SoldState implements State{
    GumbleMachine gumbleMachine;

    public SoldState(GumbleMachine gumbleMachine){
        this.gumbleMachine=gumbleMachine;
    }

    @Override
    public void dispense() {
        if(gumbleMachine.getCount()>0){
            gumbleMachine.releaseBall();
            gumbleMachine.setState(gumbleMachine.getNoQuarterState());
        }else{
            System.out.println("Oops, out of gumballs");
            gumbleMachine.setState(gumbleMachine.getSoldOutState());
        }
        
    }

    @Override
    public void ejectQuarter() {
        System.out.println("Sorry, you already turned the crank");
        
    }

    @Override
    public void insertQuarter() {
        System.out.println("Please wait, we're already giving you a gumball");
        
    }

    @Override
    public void turnCrank() {
        System.out.println("Turning twice doesn't get you another gumball!");
        
    }

}

class SoldOutState implements State{
    GumbleMachine gumbleMachine;

    public SoldOutState(GumbleMachine gumbleMachine){
        this.gumbleMachine=gumbleMachine;
    }

    @Override
    public void dispense() {
        System.out.println("No gumball dispensed");
        
    }

    @Override
    public void ejectQuarter() {
        System.out.println("You can't eject, you haven't inserted a quarter yet");
        
    }

    @Override
    public void insertQuarter() {
        System.out.println("You can't insert a quarter, the machine is sold out");
        
    }

    @Override
    public void turnCrank() {
        System.out.println("You turned, but there are no gumballs");
        
    }

}


class winnerState implements State{
    GumbleMachine gumbleMachine;

    public winnerState(GumbleMachine gumbleMachine){
        this.gumbleMachine=gumbleMachine;
    }

    @Override
    public void dispense() {
        System.out.println("You are a winner ! You get two gumballs for your quarter");
        gumbleMachine.releaseBall();
        if(gumbleMachine.getCount() == 0){
            gumbleMachine.setState(gumbleMachine.getNoQuarterState());
        }else{
            gumbleMachine.releaseBall();
            if(gumbleMachine.getCount()> 0){
                gumbleMachine.setState(gumbleMachine.getNoQuarterState());
            }else{
                System.out.println("Oops,out of gumballs!");
                gumbleMachine.setState(gumbleMachine.getSoldOutState());
            }
        }
    }

   
    @Override
    public void ejectQuarter() {
        System.out.println("Sorry, you already turned the crank");
        
    }

    @Override
    public void insertQuarter() {
        System.out.println("Please wait, we're already giving you a gumball");
        
    }

    @Override
    public void turnCrank() {
        System.out.println("Turning twice doesn't get you another gumball!");
        
    }

}