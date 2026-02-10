class Car {
    private String brand;
    private Engine engine;   // HAS-A relationship

    Car(String brand, Engine engine) {
        this.brand = brand;
        this.engine = engine;
    }

    void displayCarDetails() {
        System.out.println("Car Brand: " + brand);
        engine.displayEngineDetails();
    }
}
