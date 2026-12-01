abstract class EnergySource {
    int sourceID;
    String sourceName;
    double energyGenerated;
    EnergySource(int sourceID, String sourceName, double energyGenerated) {
        this.sourceID = sourceID;
        this.sourceName = sourceName;
        this.energyGenerated = energyGenerated;
    }
    abstract double calculateEfficiency();
    void displayDetails() {
        System.out.println("Source ID: " + sourceID);
        System.out.println("Source Name: " + sourceName);
        System.out.println("Energy Generated: " + energyGenerated + " kWh");
        System.out.printf("Efficiency: %.2f%%\n", calculateEfficiency());
        System.out.println("----------------------------");
    }
}
class SolarEnergy extends EnergySource {

    SolarEnergy(int sourceID, String sourceName, double energyGenerated) {
        super(sourceID, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 5000) * 100;
    }
}
class WindEnergy extends EnergySource {

    WindEnergy(int sourceID, String sourceName, double energyGenerated) {
        super(sourceID, sourceName, energyGenerated);
    }

    @Override
    double calculateEfficiency() {
        return (energyGenerated / 8000) * 100;
    }
}
public class MainE {
    public static void main(String[] args) {
        EnergySource source;

        source = new SolarEnergy(101, "Solar Panel", 1400);
        source.displayDetails();

        source = new WindEnergy(102, "Wind Turbine", 1600);
        source.displayDetails();
    }
}