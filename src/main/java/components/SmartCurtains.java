package components;

public class SmartCurtains extends Actuator {
    public SmartCurtains(Mediator mediator, String id) {
        super(mediator, id);
    }

    public void close() {
        performAction("close");
    }

    public void open() {
        performAction("open");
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
                        case "close":
                            close();
                            break;
                        case "open":
                            open();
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
