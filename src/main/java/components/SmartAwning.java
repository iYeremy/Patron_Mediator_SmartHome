package components;

public class SmartAwning extends Actuator {
    public SmartAwning(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void open() {
        performAction("open");
    }

    public void close() {
        performAction("close");
    }
    
    @Override
    public void receive(String message) {
        System.out.println("[SmartAwning " + id + "] recibió -> " + message);
        if (message.startsWith("CMD:")) {
            String[] parts = message.split(":", 3);
            if (parts.length == 3) {
                String targetId = parts[1];
                String action = parts[2];

                if (targetId.equals(this.id)) {
                    switch (action) {
                        case "open":
                            open();
                            break;
                        case "close":
                            close();
                            break;
                        default:
                            System.out.println("[SmartAwning " + id + "] Comando desconocido: " + action);
                    }
                } else {
                    // Command not for this device, ignore
                    System.out.println("[SmartAwning " + id + "] Ignorando comando no dirigido a este dispositivo: " + message);
                }
            } else {
                System.out.println("[SmartAwning " + id + "] Formato de comando CMD inesperado: " + message);
            }
        }
    }
}
