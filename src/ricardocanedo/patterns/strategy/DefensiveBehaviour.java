package ricardocanedo.patterns.strategy;

public class DefensiveBehaviour implements Behaviour{

    @Override
    public void move() {
        System.out.println("moving defensively...");
    }
}
