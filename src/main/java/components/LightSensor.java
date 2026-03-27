package components;

public class LightSensor extends Sensor {
    public LightSensor(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void detectLight(String condition) { // condition could be "day" or "night"
        System.out.println("[LightSensor " + id + "] detectó condición de luz: " + condition);
        send("SENSOR:Light:" + id + ":" + condition);
    }
    
    @Override
    public void receive(String message) {
        System.out.println("[LightSensor " + id + "] recibió -> " + message);
    }
}
