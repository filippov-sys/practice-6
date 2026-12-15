import java.util.*;

public class Robot implements Runnable, Swimmable, Participant{
    private String name;
    private int energy;
    private int runSpeed;
    private int swimSpeed;

    public Robot(String name, int energy, int runSpeed, int swimSpeed){
        this.name = name;
        this.energy = energy;
        this.runSpeed = runSpeed;
        this.swimSpeed = swimSpeed;
    }

    public void setEnergy(int energy){
        this.energy = energy;
    }

    public void run(int distance){
        Random random = new Random();
        int number = random.nextInt(1, 101);
        if (distance == 0) {
            System.out.println("дистанция 0");
            return;
        }
        while (distance > 0){
            if (distance > 100) {
                setEnergy(this.energy - 10);
            }
            distance -= runSpeed;
        }
    }
}
