import java.util.Random;

class CaptainsLog {

    private static final char[] PLANET_CLASSES = new char[]{'D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y'};

    private Random random;

    CaptainsLog(Random random) {
        this.random = random;
    }

    char randomPlanetClass() {
        int randomIndex = this.random.nextInt(10);
        return PLANET_CLASSES[randomIndex];
    }

    String randomShipRegistryNumber() {
        int number = 1000 + this.random.nextInt(9000);
        return "NCC-"+number;
    }

    double randomStardate() {
        double stardate = 41000.0 + 1000.0 *  this.random.nextDouble();
        return stardate;
    }
}
