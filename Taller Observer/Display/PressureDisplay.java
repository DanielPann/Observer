public class PressureDisplay {
    private float pressure;
    private Subject weatherData;

    public PressureDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    public void update() {
        
        this.pressure = weatherData.getPressure();
        display();
    }

    public void display() {
        System.out.println("Current pressure: " + pressure + " hPa");
    }
}
