public abstract class CaffeineBeverage {
    final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantCondiment()) {
            addCondiments();
        }
    }

    void boilWater() {
        System.out.println("Boiling water");
    }

    void pourInCup() {
        System.out.println("Pour into cup");
    }

    abstract void brew();

    abstract void addCondiments();

    boolean customerWantCondiment() {
        return true;
    }
}

class Tea extends CaffeineBeverage {
    public void brew() {
        System.out.println("Steeping the tea.");
    }

    public void addCondiments() {
        System.out.println("Adding Lemon.");
    }
}

class Coffee extends CaffeineBeverage {
    public void brew() {
        System.out.println("Dripping Coffee through filter.");
    }

    public void addCondiments() {
        System.out.println("Adding Sugar and Milk.");
    }
}