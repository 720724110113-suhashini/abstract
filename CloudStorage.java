
abstract class CloudStorage {

    final int maxSize = 100;

    int fileSize = 20;

    abstract void calculateCost();

    void validate() {
        System.out.println("Maximum File Size: " + maxSize + " MB");
        System.out.println("File Size: " + fileSize + " MB");

        if (fileSize <= maxSize) {
            System.out.println("File is Valid");
        } else {
            System.out.println("File is Too Large");
        }
    }

    public static void main(String[] args) {

        CloudStorage c = new CloudStorage() {

            void calculateCost() {
                int costPerMB = 2;
                int totalCost = fileSize * costPerMB;

                System.out.println("Cost Per MB: " + costPerMB);
                System.out.println("Storage Cost: " + totalCost);
            }
        };

        c.validate();
        c.calculateCost();
    }
}

