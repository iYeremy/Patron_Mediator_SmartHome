package components;

public class TemperatureSensor extends Sensor {
    public TemperatureSensor(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void detectTemperature(int temperature) {
        System.out.println("[TemperatureSensor " + id + "] detectó temperatura: " + temperature + "°C");
        send("SENSOR:Temperature:" + id + ":" + temperature);
    }
    
    @Override
    public void receive(String message) {
        System.out.println("[TemperatureSensor " + id + "] recibió -> " + message);
    }
}
