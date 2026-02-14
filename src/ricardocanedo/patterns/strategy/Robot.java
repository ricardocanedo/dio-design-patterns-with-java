package ricardocanedo.patterns.strategy;

public class Robot {

    private Behaviour behavirouStrategy;

    public void setBehaviourStrategy(Behaviour behaviour) {
        this.behavirouStrategy = behaviour;
    }

    public void move() {
        System.out.print("Robot is ");
        behavirouStrategy.move();
    }
}
