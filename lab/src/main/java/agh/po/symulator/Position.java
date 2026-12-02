package agh.po.symulator;

public class Position {
    double x;
    double y;

    public void updatePosition(double deltaX, double deltaY) {
        x += deltaX;
        y += deltaY;
    }

    public String getPosition() {
        return "Current position is: (" + x + "," + y + ")";
    }

    public void move(double celx, double cely, double speed, double deltaT) {
        double dx = celx - x;
        double dy = cely - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance > 0 && speed > 0 && deltaT > 0) {
            double droga = speed * deltaT;

            if (droga >= distance) {
                x = celx;
                y = cely;
            } else {
                // Dzielenie przez odległość daje kierunek o długości 1.
                double kierunekX = dx / distance;
                double kierunekY = dy / distance;

                updatePosition(droga * kierunekX, droga * kierunekY);
            }
        }
    }

    public Position(double xx, double yy) {
        x = xx;
        y = yy;
    }
}
