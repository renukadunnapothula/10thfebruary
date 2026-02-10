class Engine {
    private String type;
    private int horsepower;

    Engine(String type, int horsepower) {
        this.type = type;
        this.horsepower = horsepower;
    }

    void displayEngineDetails() {
        System.out.println("Engine Type: " + type);
        System.out.println("Horsepower: " + horsepower);
    }
}
