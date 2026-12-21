abstract class RobotModule {
    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module " + moduleId + " Initialized");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {
    Navigation(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Robot Navigation Started");
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Object Detection Started");
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(int id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Obstacle Avoidance Started");
    }
}

public class AutonomousRobotControl {
    public static void main(String[] args) {
        RobotModule r1 = new Navigation(101);
        RobotModule r2 = new ObjectDetection(102);
        RobotModule r3 = new ObstacleAvoidance(103);

        r1.initialize();
        r1.executeOperation();

        System.out.println();

        r2.initialize();
        r2.executeOperation();

        System.out.println();

        r3.initialize();
        r3.executeOperation();
    }
}