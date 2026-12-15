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

    
}
