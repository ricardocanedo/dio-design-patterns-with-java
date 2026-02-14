package ricardocanedo.patterns.strategy;

public class AggressiveBehaviour implements Behaviour{

    @Override
    public void move() {
        System.out.println("moving aggressively...");
    }
}
