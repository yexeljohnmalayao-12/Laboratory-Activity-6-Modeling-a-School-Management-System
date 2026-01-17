import java.util.*;

abstract class Device {
    private boolean isOn;

    public void turnOn() {
        isOn = true;
        System.out.println(getClass().getSimpleName() + " turned ON");
        showStatus();
    }

    public void turnOff() {
        isOn = false;
        System.out.println(getClass().getSimpleName() + " turned OFF");
    }

    public boolean isOn() {
        return isOn;
    }

    public abstract void showStatus();

    public static void powerDevices(List<Device> devices, boolean powerOn) {
        for (Device d : devices) {
            if (powerOn) {
                d.turnOn();
            } else {
                d.turnOff();
            }
        }
    }

    public static int countPoweredOnDevices(List<Device> devices) {
        int count = 0;
        for (Device d : devices) {
            if (d.isOn()) {
                count++;
            }
        }
        return count;
    }
}

class AirConditioner extends Device {
    private int fanSpeed;
    private int temperature;

    public AirConditioner() {
        this.fanSpeed = 3;
        this.temperature = 24;
    }

    public void setFanSpeed(int fanSpeed) {
        this.fanSpeed = fanSpeed;
        showStatus();
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        showStatus();
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("AC Status → Fan Speed: " + fanSpeed + ", Temp: " + temperature);
        }
    }
}

class LampShade extends Device {
    private int brightness;
    private String lightColor;

    public LampShade(int brightness, String lightColor) {
        this.brightness = brightness;
        this.lightColor = lightColor;
    }

    public LampShade(LampShade other) {
        this.brightness = other.brightness;
        this.lightColor = other.lightColor;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
        showStatus();
    }

    public void setLightColor(String lightColor) {
        this.lightColor = lightColor;
        showStatus();
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("Lamp Status → Brightness: " + brightness + "%, Color: " + lightColor);
        }
    }
}

class Television extends Device {
    private int channel;
    private int volume;

    public Television() {
        this.channel = 1;
        this.volume = 10;
    }

    public void setChannel(int channel) {
        this.channel = channel;
        showStatus();
    }

    public void setVolume(int volume) {
        this.volume = volume;
        showStatus();
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("TV Status → Channel: " + channel + ", Volume: " + volume + "%");
        }
    }
}

class Microwave extends Device {
    private int timer;
    private int temperature;

    public Microwave() {
        this.timer = 0;
        this.temperature = 0;
    }

    public void setTimer(int timer) {
        this.timer = timer;
        showStatus();
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        showStatus();
    }

    @Override
    public void showStatus() {
        if (isOn()) {
            System.out.println("Microwave Status → Timer: " + timer + " min, Temp: " + temperature + "°C");
        }
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {
        AirConditioner ac = new AirConditioner();

        LampShade lamp1 = new LampShade(100, "Yellow");
        LampShade lamp2 = new LampShade(lamp1);

        Television tv = new Television();
        Microwave microwave = new Microwave();

        List<Device> devices = new ArrayList<>();
        devices.add(ac);
        devices.add(lamp1);
        devices.add(lamp2);
        devices.add(tv);
        devices.add(microwave);

        Device.powerDevices(devices, true);

        ac.setTemperature(22);
        lamp1.setBrightness(80);
        tv.setChannel(5);
        microwave.setTimer(3);
        microwave.setTemperature(180);

        System.out.println("Powered ON devices: " + Device.countPoweredOnDevices(devices));

        Device.powerDevices(devices, false);
    }
}
