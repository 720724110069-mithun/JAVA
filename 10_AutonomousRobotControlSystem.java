abstract class RobotModule {
    private final String moduleId;

    RobotModule(String moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module " + moduleId + " initialized");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {
    Navigation(String id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Robot navigation is running");
    }
}

class ObjectDetection extends RobotModule {
    ObjectDetection(String id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Object detection is running");
    }
}

class ObstacleAvoidance extends RobotModule {
    ObstacleAvoidance(String id) {
        super(id);
    }

    void executeOperation() {
        System.out.println("Obstacle avoidance is running");
    }
}

public class AutonomousRobotControlSystem {
    public static void main(String[] args) {
        RobotModule navigation = new Navigation("NAV01");
        RobotModule detection = new ObjectDetection("DET01");
        RobotModule avoidance = new ObstacleAvoidance("OBS01");

        navigation.initialize();
        navigation.executeOperation();

        detection.initialize();
        detection.executeOperation();

        avoidance.initialize();
        avoidance.executeOperation();
    }
}
