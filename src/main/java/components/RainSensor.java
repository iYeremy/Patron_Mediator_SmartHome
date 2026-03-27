package components;

public class RainSensor extends Sensor {
    public RainSensor(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void detectRain(boolean isRaining) {
        System.out.println("[RainSensor " + id + "] detectó lluvia: " + (isRaining ? "Sí" : "No"));
        send("SENSOR:Rain:" + id + ":" + isRaining);
    }
    
    @Override
    public void receive(String message) {
        System.out.println("[RainSensor " + id + "] recibió -> " + message);
    }
}
