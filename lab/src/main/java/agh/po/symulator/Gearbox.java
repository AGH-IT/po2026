package agh.po.symulator;

public class Gearbox extends Component {
    int currentGear;
    final int gearCount;
    Clutch clutch;
    final double[] ratios;

    public Gearbox(int count) {
        if (count <= 0) {
            throw new IllegalArgumentException("Gear count must be positive.");
        }
        gearCount = count;
        ratios = new double[count + 1]; // Index 0 is neutral and stays at 0.0.
        for (int i = 1; i <= count; i++) {
            ratios[i] = i * 0.01;
        }
    }

    public void gearUp() {
        if (clutch != null && clutch.clutchState && currentGear < gearCount) {
            currentGear++;
        }
    }

    public void gearDown() {
        if (clutch != null && clutch.clutchState && currentGear > 0) {
            currentGear--;
        }
    }

    public double getCurrentRatio() {
        return ratios[currentGear];
    }
}
