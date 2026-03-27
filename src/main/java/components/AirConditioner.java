package components;

public class AirConditioner extends Actuator {
    public AirConditioner(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void turnOn() {
        performAction("turn_on");
    }

    public void turnOff() {
        performAction("turn_off");
    }
    
    @Override
    public void receive(String message) {
        System.out.println("[" + this.getClass().getSimpleName() + " " + id + "] recibió -> " + message);
        if (message.startsWith("CMD:")) {
            String[] parts = message.split(":", 3);
            if (parts.length == 3) {
                String targetId = parts[1];
                String action = parts[2];

                if (targetId.equals(this.id)) {
                    switch (action) {
                        case "turn_on":
                            turnOn();
                            break;
                        case "turn_off":
                            turnOff();
                            break;
                        default:
                            System.out.println("[" + this.getClass().getSimpleName() + " " + id + "] Comando desconocido: " + action);
                    }
                } else {
                    // Command not for this device, ignore
                    System.out.println("[" + this.getClass().getSimpleName() + " " + id + "] Ignorando comando no dirigido a este dispositivo: " + message);
                }
            } else {
                System.out.println("[" + this.getClass().getSimpleName() + " " + id + "] Formato de comando CMD inesperado: " + message);
            }
        }
    }
}
