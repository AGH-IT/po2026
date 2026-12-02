package agh.po.symulator;

public class Engine extends Component {
    final int maxengSpeed = 5000;
    int engSpeed;
    final int defengSpeed;

    public Engine(int speed, String emodel) {
        if (speed < 1) {
            speed = 1;
        } else if (speed > maxengSpeed) {
            speed = maxengSpeed;
        }
        defengSpeed = speed;
        model = emodel;
    }

    public void start() {
        engSpeed = defengSpeed;
    }

    public void stop() {
        engSpeed = 0;
    }

    public void increaseSpeed() {
        if (engSpeed == 0) {
            return;
        }
        engSpeed += 100;
        if (engSpeed > maxengSpeed) {
            engSpeed = maxengSpeed;
        }
    }

    public void decreaseSpeed() {
        if (engSpeed == 0) {
            return;
        }
        engSpeed -= 100;
        if (engSpeed < defengSpeed) {
            engSpeed = defengSpeed;
        }
    }
}
