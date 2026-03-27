/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package app;

import components.*;

/**
 *
 * @author MyM
 */
public class Main {
    public static void main(String[] args) {
        SmartHub hub = new SmartHub();

        // Sensores
        TemperatureSensor tempSensor = new TemperatureSensor(hub, "TS1");
        LightSensor lightSensor = new LightSensor(hub, "LS1");
        RainSensor rainSensor = new RainSensor(hub, "RS1");

        // Actuadores
        AirConditioner ac = new AirConditioner(hub, "AC1");
        SmartCurtains curtains = new SmartCurtains(hub, "SC1");
        SmartAwning awning = new SmartAwning(hub, "SA1");

        System.out.println("--- ESCENARIO 1: CALOR ---");
        tempSensor.detectTemperature(35); // > 30, debería encender AC

        System.out.println("\n--- ESCENARIO 2: NOCHE ---");
        lightSensor.detectLight("night"); // debería cerrar cortinas

        System.out.println("\n--- ESCENARIO 3: LLUVIA ---");
        rainSensor.detectRain(true); // debería abrir toldo

        System.out.println("\n--- ESCENARIO 4: CONDICIONES NORMALES ---");
        tempSensor.detectTemperature(25); // no debería hacer nada
        lightSensor.detectLight("day");   // no debería hacer nada
        rainSensor.detectRain(false);      // no debería hacer nada
    }
}
