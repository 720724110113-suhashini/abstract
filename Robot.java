
abstract class Robot {

    final int moduleId = 101;

    abstract void execute();

    void initialize() {
        System.out.println("Robot Initialized");
        System.out.println("Module ID: " + moduleId);
    }

    public static void main(String[] args) {

        Robot r = new Robot() {

            void execute() {
                System.out.println("Robot Navigation Started");
                System.out.println("Object Detection Started");
                System.out.println("Obstacle Avoidance Started");
            }
        };

        r.initialize();
        r.execute();
    }
}

