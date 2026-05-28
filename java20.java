// Практика 1 и 2: перечисление с инициализацией и методом
public enum Planet {
    MERCURY(3.3e23, 2.4e6),
    VENUS(4.87e24, 6.05e6),
    EARTH(5.97e24, 6.37e6),
    MARS(6.42e23, 3.39e6);

    private double mass;
    private double radius;

    Planet(double mass, double radius) {
        this.mass = mass;
        this.radius = radius;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }

    public double getSurfaceGravity() {
        return 6.67e-11 * mass / (radius * radius);
    }
}

public class Main {
    public static void main(String[] args) {
        Planet earth = Planet.EARTH;
        System.out.println("Масса Земли: " + earth.getMass());
        System.out.println("Гравитация: " + earth.getSurfaceGravity());

        for (Planet p : Planet.values()) {
            System.out.println(p + ": " + p.getSurfaceGravity());
        }
    }
}