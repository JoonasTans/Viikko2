public class Car {
    private String brand;
    private String model;
    private int speed;

    public Car() {
        brand = "";
        model = "";
        speed = 0;
    }

    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
        this.speed = 0;

    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

     public void setModel(String model) {
        this.model = model;
    }

    public void status() {
        System.out.println("Auto: " + brand + " " + model + ", Nopeus: " + speed + " km/h");
    }

    public void accelerate(int y) {
        if (y < 0) {
            System.out.println("Nopeuden täytyy olla positiivinen luku.");
            return;
        }
        speed = speed + y;

    }
    public void decelerate(int x) {
        if (x < 0) {
            System.out.println("Nopeuden täytyy olla positiivinen luku.");
            return;
        }
        if(speed < x) {
            speed = 0;
        } else {
            speed = speed - x;
        }
        
        
    }
}

