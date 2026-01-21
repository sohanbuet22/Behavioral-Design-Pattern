public interface FlyBehavior {
    public void fly();
}

class FlyWithWings implements FlyBehavior{
    public void fly(){
        System.out.println("I am flying");
    }
}

class FlyNoWay implements FlyBehavior{
    public void fly(){
        System.out.println("I can't fly");
    }
}

class FlyWithRocket implements FlyBehavior{
    public void fly(){
        System.out.println("Hey! I'm flying with Rocket.");
    }
}