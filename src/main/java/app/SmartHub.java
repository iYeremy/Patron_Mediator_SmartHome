/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import components.Device;
import components.Mediator;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author MyM
 */
public class SmartHub implements Mediator {
    private final List<Device> devices = new ArrayList<>();

    @Override
    public void registerDevice(Device device) {
        if (!devices.contains(device)) {
            devices.add(device);
        }
    }

    @Override
    public void send(String message, Device sender) {
        System.out.println("[SmartHub] Procesando evento de " + sender.getId() + ": " + message);

        if (message.startsWith("SENSOR:")) {
            String[] parts = message.split(":");
            if (parts.length >= 4) {
                String sensorType = parts[1];
                String sensorId = parts[2];
                String value = parts[3];

                switch (sensorType) {
                    case "Temperature":
                        handleTemperature(Integer.parseInt(value));
                        break;
                    case "Light":
                        handleLight(value);
                        break;
                    case "Rain":
                        handleRain(Boolean.parseBoolean(value));
                        break;
                }
            }
        }
    }

    private void handleTemperature(int temp) {
        if (temp > 30) {
            System.out.println("[SmartHub] ¡Calor detectado (" + temp + "°C)! Encendiendo Aire Acondicionado...");
            sendCommandToType("AirConditioner", "turn_on");
        }
    }

    private void handleLight(String condition) {
        if ("night".equalsIgnoreCase(condition)) {
            System.out.println("[SmartHub] Es de noche. Cerrando cortinas...");
            sendCommandToType("SmartCurtains", "close");
        }
    }

    private void handleRain(boolean isRaining) {
        if (isRaining) {
            System.out.println("[SmartHub] ¡Lluvia detectada! Desplegando toldo...");
            sendCommandToType("SmartAwning", "open");
        }
    }

    private void sendCommandToType(String deviceType, String action) {
        for (Device d : devices) {
            if (d.getClass().getSimpleName().equals(deviceType)) {
                d.receive("CMD:" + d.getId() + ":" + action);
            }
        }
    }
}
