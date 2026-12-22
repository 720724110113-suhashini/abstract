
abstract class SmartHome {

    final int deviceId = 101;

    abstract void switchOn();

    void switchOff() {
        System.out.println("Device Switched OFF");
    }

    void display() {
        System.out.println("Device ID: " + deviceId);
    }

    public static void main(String[] args) {

        SmartHome s = new SmartHome() {

            void switchOn() {
                System.out.println("Light Switched ON");
            }
        };

        s.display();
        s.switchOn();
        s.switchOff();
    }
}
